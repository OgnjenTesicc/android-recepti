package com.example.androidrecepti.ui.profile;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.androidrecepti.R;
import com.example.androidrecepti.data.remote.firestore.FirestoreProfileImageManager;
import com.example.androidrecepti.data.remote.firestore.FirestoreRecipeCountManager;
import com.example.androidrecepti.data.remote.firestore.FirestorePublicProfileCallback;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserManager;
import com.example.androidrecepti.domain.model.PublicProfile;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

/** Read-only public profile, reusable from a recipe or a comment in the future. */
public class PublicProfileActivity extends AppCompatActivity {

    private static final String EXTRA_USER_ID = "public_profile_user_id";

    private final FirestoreUserManager userManager = new FirestoreUserManager();
    private final FirestoreProfileImageManager imageManager = new FirestoreProfileImageManager();
    private final FirestoreRecipeCountManager recipeCountManager = new FirestoreRecipeCountManager();

    private String userId;
    private String viewerId;
    private int loadRequest;

    public static Intent newIntent(Context context, String userId) {
        return new Intent(context, PublicProfileActivity.class)
                .putExtra(EXTRA_USER_ID, userId);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_public_profile);

        View root = findViewById(R.id.publicProfileRoot);
        int left = root.getPaddingLeft();
        int top = root.getPaddingTop();
        int right = root.getPaddingRight();
        int bottom = root.getPaddingBottom();
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());
            view.setPadding(left + bars.left, top + bars.top,
                    right + bars.right, bottom + bars.bottom);
            return insets;
        });
        ViewCompat.requestApplyInsets(root);

        findViewById(R.id.publicProfileBackButton).setOnClickListener(v -> finish());
        findViewById(R.id.publicProfileRetryButton).setOnClickListener(v -> loadProfile());

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        userId = getIntent().getStringExtra(EXTRA_USER_ID);

        if (user == null || !user.isEmailVerified() || userId == null
                || userId.isEmpty() || userId.contains("/")) {
            finish();
            return;
        }

        viewerId = user.getUid();
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (!hasActiveSession()) {
            finish();
            return;
        }
        loadProfile();
    }

    private boolean hasActiveSession() {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        return user != null && user.isEmailVerified() && user.getUid().equals(viewerId);
    }

    private boolean isCurrent(int request) {
        return !isFinishing() && !isDestroyed() && hasActiveSession()
                && request == loadRequest;
    }

    private void loadProfile() {
        if (!hasActiveSession()) {
            finish();
            return;
        }

        int request = ++loadRequest;
        findViewById(R.id.publicProfileContent).setVisibility(View.GONE);
        findViewById(R.id.publicProfileRetryButton).setVisibility(View.GONE);
        findViewById(R.id.publicProfileStatus).setVisibility(View.GONE);
        findViewById(R.id.publicProfileProgress).setVisibility(View.VISIBLE);

        userManager.getPublicProfile(userId, new FirestorePublicProfileCallback() {
            @Override
            public void onSuccess(PublicProfile profile) {
                if (!isCurrent(request)) {
                    return;
                }

                if (profile == null || !userId.equals(profile.getId())
                        || profile.getUsername() == null || profile.getUsername().isEmpty()) {
                    showError();
                    return;
                }

                ((TextView) findViewById(R.id.publicUsernameTextView)).setText(profile.getUsername());
                ((TextView) findViewById(R.id.publicRegionTextView)).setText(
                        valueOrDefault(profile.getRegion(), R.string.profile_region_missing));
                ((TextView) findViewById(R.id.publicBioTextView)).setText(
                        valueOrDefault(profile.getBio(), R.string.profile_bio_missing));

                findViewById(R.id.publicProfileProgress).setVisibility(View.GONE);
                findViewById(R.id.publicProfileContent).setVisibility(View.VISIBLE);
                loadImage(request);
                loadRecipeCount(request);
            }

            @Override
            public void onFailure(Exception exception) {
                if (isCurrent(request)) {
                    showError();
                }
            }
        });
    }

    private String valueOrDefault(String value, int resource) {
        return value == null || value.trim().isEmpty() ? getString(resource) : value;
    }

    private void loadRecipeCount(int request) {
        TextView countView = findViewById(R.id.publicRecipeCountTextView);
        countView.setText(R.string.profile_recipe_count_loading);

        recipeCountManager.countPublishedByAuthor(userId)
                .addOnSuccessListener(count -> {
                    if (isCurrent(request)) {
                        countView.setText(String.valueOf(count));
                    }
                })
                .addOnFailureListener(exception -> {
                    if (isCurrent(request)) {
                        countView.setText(R.string.profile_recipe_count_unavailable);
                    }
                });
    }

    private void loadImage(int request) {
        ImageView image = findViewById(R.id.publicProfileImageView);
        image.setImageResource(android.R.drawable.ic_menu_myplaces);

        imageManager.getImage(userId)
                .addOnSuccessListener(bytes -> {
                    if (!isCurrent(request)) {
                        return;
                    }

                    Bitmap bitmap = ProfileImageProcessor.decodeStoredImage(bytes);
                    if (bitmap != null) {
                        image.setImageBitmap(bitmap);
                    } else if (bytes != null) {
                        showImageError();
                    }
                })
                .addOnFailureListener(exception -> {
                    if (isCurrent(request)) {
                        showImageError();
                    }
                });
    }

    private void showImageError() {
        Toast.makeText(this, R.string.profile_image_load_failed, Toast.LENGTH_SHORT).show();
    }

    private void showError() {
        findViewById(R.id.publicProfileProgress).setVisibility(View.GONE);
        findViewById(R.id.publicProfileContent).setVisibility(View.GONE);

        TextView status = findViewById(R.id.publicProfileStatus);
        status.setText(R.string.public_profile_load_failed);
        status.setVisibility(View.VISIBLE);
        findViewById(R.id.publicProfileRetryButton).setVisibility(View.VISIBLE);
    }
}
