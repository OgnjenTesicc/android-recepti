package com.example.androidrecepti.ui.profile;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.androidrecepti.MainActivity;
import com.example.androidrecepti.R;
import com.example.androidrecepti.data.remote.auth.AuthService;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserCallback;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserManager;
import com.example.androidrecepti.data.remote.firestore.UserRoleCallback;
import com.example.androidrecepti.domain.model.User;
import com.example.androidrecepti.domain.model.UserRole;
import com.example.androidrecepti.ui.admin.AdminUsersActivity;
import com.example.androidrecepti.ui.auth.ChangePasswordActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class ProfileFragment extends Fragment {

    private AuthService authService;
    private FirestoreUserManager firestoreUserManager;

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
        }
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