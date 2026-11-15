package com.example.androidrecepti.ui.profile;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.androidrecepti.R;
import com.example.androidrecepti.data.remote.auth.FirebaseAuthCallback;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserManager;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserCallback;
import com.example.androidrecepti.data.repository.RepositoryProvider;
import com.example.androidrecepti.data.repository.UserRepositoryImpl;
import com.example.androidrecepti.domain.model.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EditProfileActivity extends AppCompatActivity {

    private EditText regionEditText;
    private EditText bioEditText;
    private Button saveProfileButton;
    private FirestoreUserManager firestoreUserManager;
    private UserRepositoryImpl userRepository;
    private User currentUser;
    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        regionEditText = findViewById(R.id.editRegionEditText);
        bioEditText = findViewById(R.id.editBioEditText);
        saveProfileButton = findViewById(R.id.saveProfileButton);

        firestoreUserManager = new FirestoreUserManager();

        userRepository = RepositoryProvider
                .getInstance(getApplicationContext())
                .getUserRepository();

        loadProfile();

        saveProfileButton.setOnClickListener(v -> saveProfile());
    }

    private void loadProfile() {

        FirebaseUser firebaseUser =
                FirebaseAuth.getInstance().getCurrentUser();

        if (firebaseUser == null) {
            Toast.makeText(
                    this,
                    "Korisnik nije prijavljen.",
                    Toast.LENGTH_SHORT
            ).show();

            finish();
            return;
        }

        firestoreUserManager.getUser(
                firebaseUser.getUid(),
                new FirestoreUserCallback() {

                    @Override
                    public void onSuccess(User user) {

                        currentUser = user;

                        regionEditText.setText(
                                user.getRegion() == null ? "" : user.getRegion()
                        );

                        bioEditText.setText(
                                user.getBio() == null ? "" : user.getBio()
                        );
                    }

                    @Override
                    public void onFailure(Exception exception) {

                        Toast.makeText(
                                EditProfileActivity.this,
                                exception.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }

    private void saveProfile() {

        if (currentUser == null) {
            Toast.makeText(
                    this,
                    "Podaci korisnika još nisu učitani.",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        String region = regionEditText.getText().toString().trim();
        String bio = bioEditText.getText().toString().trim();

        saveProfileButton.setEnabled(false);

        firestoreUserManager.updateProfileFields(
                currentUser.getId(),
                region,
                bio,
                new FirebaseAuthCallback() {

                    @Override
                    public void onSuccess() {

                        currentUser.setRegion(region);
                        currentUser.setBio(bio);

                        executor.execute(() -> {

                            User existingUser =
                                    userRepository.getById(currentUser.getId());

                            if (existingUser == null) {
                                userRepository.insert(currentUser);
                            } else {
                                userRepository.update(currentUser);
                            }

                            runOnUiThread(() -> {

                                Toast.makeText(
                                        EditProfileActivity.this,
                                        "Profil je uspešno izmenjen.",
                                        Toast.LENGTH_SHORT
                                ).show();

                                finish();
                            });
                        });
                    }

                    @Override
                    public void onFailure(Exception exception) {

                        saveProfileButton.setEnabled(true);

                        Toast.makeText(
                                EditProfileActivity.this,
                                exception.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}
