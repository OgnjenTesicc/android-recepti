package com.example.androidrecepti.ui.profile;

import android.content.Intent;
import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.androidrecepti.MainActivity;
import com.example.androidrecepti.R;
import com.example.androidrecepti.data.remote.auth.AuthService;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserCallback;
import com.example.androidrecepti.data.remote.firestore.FirestoreProfileImageManager;
import com.example.androidrecepti.data.remote.firestore.FirestoreRecipeCountManager;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserManager;
import com.example.androidrecepti.data.remote.firestore.UserRoleCallback;
import com.example.androidrecepti.domain.model.User;
import com.example.androidrecepti.domain.model.UserRole;
import com.example.androidrecepti.ui.admin.AdminUsersActivity;
import com.example.androidrecepti.ui.auth.ChangePasswordActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProfileFragment extends Fragment {

    private AuthService authService;
    private FirestoreUserManager firestoreUserManager;
    private FirestoreProfileImageManager imageManager;
    private FirestoreRecipeCountManager recipeCountManager;
    private int recipeCountRequest;

    private final ExecutorService imageExecutor = Executors.newSingleThreadExecutor();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final ActivityResultLauncher<String> imagePicker =
            registerForActivityResult(new ActivityResultContracts.GetContent(),
                    this::onImageSelected);

    private boolean imageBusy;
    private boolean hasImage;
    private int imageRequest;

    public ProfileFragment() {
        super(R.layout.fragment_profile);
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState
    ) {
        super.onViewCreated(view, savedInstanceState);

        authService = new AuthService(
                requireContext().getApplicationContext()
        );

        firestoreUserManager = new FirestoreUserManager();
        imageManager = new FirestoreProfileImageManager();
        recipeCountManager = new FirestoreRecipeCountManager();

        view.findViewById(R.id.changeProfileImageButton)
                .setOnClickListener(v -> {
                    if (!imageBusy) {
                        imagePicker.launch("image/*");
                    }
                });

        view.findViewById(R.id.removeProfileImageButton)
                .setOnClickListener(v -> new AlertDialog.Builder(requireContext())
                        .setMessage(R.string.profile_image_remove_confirm)
                        .setPositiveButton(R.string.profile_image_confirm,
                                (dialog, which) -> removeProfileImage())
                        .setNegativeButton(R.string.profile_image_cancel, null)
                        .show());

        updateImageButtons(view);

        view.findViewById(R.id.otherProfilesButton)
                .setOnClickListener(v ->
                        startActivity(new Intent(requireContext(), UserProfilesActivity.class))
                );

        view.findViewById(R.id.editProfileButton)
                .setOnClickListener(v ->
                        startActivity(new Intent(
                                requireContext(),
                                EditProfileActivity.class
                        ))
                );

        view.findViewById(R.id.changePasswordButton)
                .setOnClickListener(v ->
                        startActivity(new Intent(
                                requireContext(),
                                ChangePasswordActivity.class
                        ))
                );

        view.findViewById(R.id.adminButton)
                .setOnClickListener(v ->
                        startActivity(new Intent(
                                requireContext(),
                                AdminUsersActivity.class
                        ))
                );

        view.findViewById(R.id.logoutButton)
                .setOnClickListener(v -> logout());
    }

    @Override
    public void onResume() {
        super.onResume();

        View view = getView();

        if (view != null) {
            loadProfile(view);
            loadUserRole(view);
            loadRecipeCount(view);
            if (!imageBusy) {
                loadProfileImage(view);
            }
        }
    }

    private void loadRecipeCount(View view) {
        String userId = currentUserId();
        if (userId == null) {
            return;
        }

        int request = ++recipeCountRequest;
        TextView countView = view.findViewById(R.id.profileRecipeCountTextView);
        countView.setText(R.string.profile_recipe_count_loading);

        recipeCountManager.countPublishedByAuthor(userId)
                .addOnSuccessListener(count -> {
                    if (getView() == view && request == recipeCountRequest
                            && userId.equals(currentUserId())) {
                        countView.setText(String.valueOf(count));
                    }
                })
                .addOnFailureListener(exception -> {
                    if (getView() == view && request == recipeCountRequest
                            && userId.equals(currentUserId())) {
                        Log.w("ProfileFragment", "Recipe count load failed", exception);
                        countView.setText(R.string.profile_recipe_count_unavailable);
                    }
                });
    }

    private void loadProfileImage(View view) {
        String userId = currentUserId();
        if (userId == null) {
            return;
        }

        int request = ++imageRequest;
        imageManager.getImage(userId)
                .addOnSuccessListener(bytes -> {
                    if (!isImageRequestCurrent(view, userId, request)) {
                        return;
                    }

                    hasImage = bytes != null;
                    Bitmap bitmap = ProfileImageProcessor.decodeStoredImage(bytes);
                    showImage(view, bitmap);
                    updateImageButtons(view);

                    if (bytes != null && bitmap == null) {
                        Toast.makeText(requireContext(), R.string.profile_image_load_failed,
                                Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(exception -> {
                    if (isImageRequestCurrent(view, userId, request)) {
                        Log.w("ProfileFragment", "Profile image load failed", exception);
                        Toast.makeText(requireContext(), R.string.profile_image_load_failed,
                                Toast.LENGTH_SHORT).show();
                    }
                });
    }

    private void onImageSelected(Uri uri) {
        View view = getView();
        String userId = currentUserId();
        if (uri == null || view == null || userId == null || imageBusy) {
            return;
        }

        int request = ++imageRequest;
        imageBusy = true;
        updateImageButtons(view);

        ContentResolver resolver = requireContext().getApplicationContext().getContentResolver();

        imageExecutor.execute(() -> {
            try {
                byte[] bytes = ProfileImageProcessor.compress(resolver, uri);
                Bitmap preview = ProfileImageProcessor.decodeStoredImage(bytes);
                if (preview == null) {
                    throw new IllegalStateException("Invalid compressed image.");
                }

                mainHandler.post(() -> {
                    if (!isImageRequestCurrent(view, userId, request)) {
                        preview.recycle();
                        return;
                    }

                    imageManager.saveImage(userId, bytes)
                            .addOnSuccessListener(unused -> {
                                if (!isImageRequestCurrent(view, userId, request)) {
                                    preview.recycle();
                                    return;
                                }
                                hasImage = true;
                                imageBusy = false;
                                showImage(view, preview);
                                updateImageButtons(view);
                                Toast.makeText(requireContext(), R.string.profile_image_saved,
                                        Toast.LENGTH_SHORT).show();
                            })
                            .addOnFailureListener(exception -> {
                                preview.recycle();
                                imageOperationFailed(view, userId, request,
                                        R.string.profile_image_save_failed, exception);
                            });
                });
            } catch (Exception exception) {
                mainHandler.post(() -> imageOperationFailed(view, userId, request,
                        R.string.profile_image_invalid, exception));
            }
        });
    }

    private void removeProfileImage() {
        View view = getView();
        String userId = currentUserId();

        if (view == null || userId == null || imageBusy || !hasImage) {
            return;
        }

        int request = ++imageRequest;
        imageBusy = true;
        updateImageButtons(view);

        imageManager.removeImage(userId)
                .addOnSuccessListener(unused -> {
                    if (!isImageRequestCurrent(view, userId, request)) {
                        return;
                    }
                    hasImage = false;
                    imageBusy = false;
                    showImage(view, null);
                    updateImageButtons(view);
                    Toast.makeText(requireContext(), R.string.profile_image_removed,
                            Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(exception -> imageOperationFailed(
                        view, userId, request, R.string.profile_image_remove_failed, exception));
    }

    private void imageOperationFailed(View view, String userId, int request,
                                      int messageId, Exception exception) {
        if (!isImageRequestCurrent(view, userId, request)) {
            return;
        }

        imageBusy = false;
        updateImageButtons(view);
        Log.w("ProfileFragment", "Profile image operation failed", exception);
        Toast.makeText(requireContext(), messageId, Toast.LENGTH_LONG).show();
        loadProfileImage(view);
    }

    private void showImage(View view, Bitmap bitmap) {
        ImageView imageView = view.findViewById(R.id.profileImageView);

        if (bitmap == null) {
            imageView.setImageResource(android.R.drawable.ic_menu_myplaces);
        } else {
            imageView.setImageBitmap(bitmap);
        }
    }

    private void updateImageButtons(View view) {
        view.findViewById(R.id.profileImageProgress).setVisibility(imageBusy ? View.VISIBLE : View.GONE);
        view.findViewById(R.id.changeProfileImageButton).setEnabled(!imageBusy);
        view.findViewById(R.id.removeProfileImageButton).setEnabled(!imageBusy && hasImage);
    }

    private String currentUserId() {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        return user != null && user.isEmailVerified() ? user.getUid() : null;
    }

    private boolean isImageRequestCurrent(View view, String userId, int request) {
        return getView() == view && request == imageRequest
                && userId.equals(currentUserId());
    }

    @Override
    public void onDestroyView() {
        ++imageRequest;
        ++recipeCountRequest;
        imageBusy = false;
        hasImage = false;
        super.onDestroyView();
    }

    @Override
    public void onDestroy() {
        imageExecutor.shutdownNow();
        super.onDestroy();
    }

    private void loadProfile(View view) {

        FirebaseUser firebaseUser =
                FirebaseAuth.getInstance().getCurrentUser();

        if (firebaseUser == null) {
            logout();
            return;
        }

        firestoreUserManager.getUser(
                firebaseUser.getUid(),
                new FirestoreUserCallback() {

                    @Override
                    public void onSuccess(User user) {

                        if (getView() != view) {
                            return;
                        }

                        TextView username = view.findViewById(
                                R.id.profileUsernameTextView
                        );

                        TextView email = view.findViewById(
                                R.id.profileEmailTextView
                        );

                        TextView region = view.findViewById(
                                R.id.profileRegionTextView
                        );

                        TextView bio = view.findViewById(
                                R.id.profileBioTextView
                        );

                        username.setText(user.getUsername());
                        email.setText(user.getEmail());

                        region.setText(
                                user.getRegion() == null
                                        || user.getRegion().isEmpty()
                                        ? getString(R.string.profile_region_missing)
                                        : user.getRegion()
                        );

                        bio.setText(
                                user.getBio() == null
                                        || user.getBio().isEmpty()
                                        ? getString(R.string.profile_bio_missing)
                                        : user.getBio()
                        );
                    }

                    @Override
                    public void onFailure(Exception exception) {

                        if (getView() != view) {
                            return;
                        }

                        Toast.makeText(
                                requireContext(),
                                exception.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }

    private void loadUserRole(View view) {

        Button adminButton =
                view.findViewById(R.id.adminButton);

        adminButton.setVisibility(View.GONE);

        authService.getCurrentUserRole(
                new UserRoleCallback() {

                    @Override
                    public void onSuccess(UserRole role) {

                        if (getView() != view) {
                            return;
                        }

                        adminButton.setVisibility(
                                role == UserRole.ADMIN
                                        ? View.VISIBLE
                                        : View.GONE
                        );
                    }

                    @Override
                    public void onFailure(Exception exception) {

                        if (getView() != view) {
                            return;
                        }

                        adminButton.setVisibility(View.GONE);
                    }
                }
        );
    }

    private void logout() {

        authService.logout();

        Intent intent = new Intent(
                requireContext(),
                MainActivity.class
        );

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK
                        | Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        startActivity(intent);

        requireActivity().finish();
    }
}
