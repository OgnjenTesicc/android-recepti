package com.example.androidrecepti.ui.profile;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.androidrecepti.R;
import com.example.androidrecepti.data.remote.auth.FirebaseAuthCallback;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserManager;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserCallback;
import com.example.androidrecepti.data.repository.RepositoryProvider;
import com.example.androidrecepti.data.repository.UserRepositoryImpl;
import com.example.androidrecepti.domain.model.User;
import com.example.androidrecepti.domain.validation.ProfilePolicy;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EditProfileActivity extends AppCompatActivity {

    private static final ExecutorService CACHE_EXECUTOR = Executors.newSingleThreadExecutor();

    private EditText regionEditText;
    private EditText bioEditText;
    private TextInputLayout regionLayout;
    private TextInputLayout bioLayout;
    private Button saveProfileButton;
    private View progress;
    private FirestoreUserManager firestoreUserManager;
    private UserRepositoryImpl userRepository;
    private User currentUser;
    private String userId;
    private boolean saving;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        View root = findViewById(R.id.editProfileRoot);
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });
        ViewCompat.requestApplyInsets(root);

        regionEditText = findViewById(R.id.editRegionEditText);
        bioEditText = findViewById(R.id.editBioEditText);
        regionLayout = findViewById(R.id.editRegionLayout);
        bioLayout = findViewById(R.id.editBioLayout);
        saveProfileButton = findViewById(R.id.saveProfileButton);
        progress = findViewById(R.id.editProfileProgress);

        firestoreUserManager = new FirestoreUserManager();
        userRepository = RepositoryProvider.getInstance(getApplicationContext())
                .getUserRepository();

        findViewById(R.id.editProfileBackButton).setOnClickListener(v -> {
            if (!saving) {
                finish();
            }
        });
        saveProfileButton.setOnClickListener(v -> saveProfile());

        FirebaseUser firebaseUser = FirebaseAuth.getInstance().getCurrentUser();
        if (firebaseUser == null || !firebaseUser.isEmailVerified()) {
            finish();
            return;
        }
        userId = firebaseUser.getUid();

        setFormEnabled(false);
        progress.setVisibility(View.VISIBLE);
        loadProfile();
    }

    private boolean canUpdateUi() {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        return !isDestroyed() && !isFinishing() && user != null
                && user.isEmailVerified() && user.getUid().equals(userId);
    }

    private void setFormEnabled(boolean enabled) {
        regionEditText.setEnabled(enabled);
        bioEditText.setEnabled(enabled);
        saveProfileButton.setEnabled(enabled);
    }

    private void loadProfile() {
        firestoreUserManager.getUser(userId, new FirestoreUserCallback() {
            @Override
            public void onSuccess(User user) {
                if (!canUpdateUi()) {
                    return;
                }
                if (user == null || !userId.equals(user.getId())) {
                    onFailure(new IllegalStateException("Invalid profile."));
                    return;
                }
                currentUser = user;
                ((TextView) findViewById(R.id.editUsernameValue)).setText(user.getUsername());
                regionEditText.setText(ProfilePolicy.normalize(user.getRegion()));
                bioEditText.setText(ProfilePolicy.normalize(user.getBio()));
                progress.setVisibility(View.GONE);
                setFormEnabled(true);
            }

            @Override
            public void onFailure(Exception exception) {
                if (canUpdateUi()) {
                    Log.w("EditProfileActivity", "Profile load failed", exception);
                    progress.setVisibility(View.GONE);
                    Toast.makeText(EditProfileActivity.this, R.string.edit_profile_load_failed,
                            Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    private void saveProfile() {
        if (currentUser == null || saving || !canUpdateUi()) {
            return;
        }

        String region = ProfilePolicy.normalize(regionEditText.getText().toString());
        String bio = ProfilePolicy.normalize(bioEditText.getText().toString());

        regionLayout.setError(null);
        bioLayout.setError(null);

        boolean valid = true;
        if (!ProfilePolicy.isValidRegion(region, true)) {
            regionLayout.setError(getString(R.string.edit_profile_region_invalid));
            regionEditText.requestFocus();
            valid = false;
        }
        if (!ProfilePolicy.isValidBio(bio)) {
            bioLayout.setError(getString(R.string.edit_profile_bio_invalid));
            if (valid) {
                bioEditText.requestFocus();
            }
            valid = false;
        }
        if (!valid) {
            return;
        }

        saving = true;
        setFormEnabled(false);
        progress.setVisibility(View.VISIBLE);

        User user = currentUser;
        firestoreUserManager.updateProfileFields(user, region, bio,
                new FirebaseAuthCallback() {
                    @Override
                    public void onSuccess() {
                        user.setRegion(region);
                        user.setBio(bio);

                        CACHE_EXECUTOR.execute(() -> {
                            boolean cached = true;
                            try {
                                if (userRepository.getById(user.getId()) == null) {
                                    userRepository.insert(user);
                                } else {
                                    userRepository.update(user);
                                }
                            } catch (Exception exception) {
                                cached = false;
                                Log.w("EditProfileActivity", "Profile cache update failed", exception);
                            }

                            boolean cacheUpdated = cached;
                            runOnUiThread(() -> {
                                if (!canUpdateUi()) {
                                    return;
                                }
                                saving = false;
                                progress.setVisibility(View.GONE);
                                Toast.makeText(EditProfileActivity.this,
                                        cacheUpdated ? R.string.edit_profile_saved
                                                : R.string.edit_profile_cache_failed,
                                        Toast.LENGTH_LONG).show();
                                finish();
                            });
                        });
                    }

                    @Override
                    public void onFailure(Exception exception) {
                        if (!canUpdateUi()) {
                            return;
                        }
                        saving = false;
                        progress.setVisibility(View.GONE);
                        setFormEnabled(true);
                        Log.w("EditProfileActivity", "Profile save failed", exception);
                        Toast.makeText(EditProfileActivity.this, R.string.edit_profile_save_failed,
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
}
