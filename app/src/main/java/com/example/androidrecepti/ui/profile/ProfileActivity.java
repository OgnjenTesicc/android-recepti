package com.example.androidrecepti.ui.profile;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.androidrecepti.R;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserManager;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserCallback;
import com.example.androidrecepti.domain.model.User;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import android.widget.Button;
import android.content.Intent;

public class ProfileActivity extends AppCompatActivity {

    private TextView usernameTextView;
    private TextView emailTextView;
    private TextView regionTextView;
    private TextView bioTextView;
    private Button editProfileButton;

    private FirestoreUserManager firestoreUserManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        usernameTextView = findViewById(R.id.profileUsernameTextView);
        emailTextView = findViewById(R.id.profileEmailTextView);
        regionTextView = findViewById(R.id.profileRegionTextView);
        bioTextView = findViewById(R.id.profileBioTextView);

        editProfileButton = findViewById(R.id.editProfileButton);

        editProfileButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    ProfileActivity.this,
                    EditProfileActivity.class
            );

            startActivity(intent);
        });

        firestoreUserManager = new FirestoreUserManager();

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

                        usernameTextView.setText(user.getUsername());
                        emailTextView.setText(user.getEmail());

                        if (user.getRegion() != null
                                && !user.getRegion().isEmpty()) {
                            regionTextView.setText(user.getRegion());
                        } else {
                            regionTextView.setText("Nije unet");
                        }

                        if (user.getBio() != null
                                && !user.getBio().isEmpty()) {
                            bioTextView.setText(user.getBio());
                        } else {
                            bioTextView.setText("Biografija nije uneta");
                        }
                    }

                    @Override
                    public void onFailure(Exception exception) {

                        Toast.makeText(
                                ProfileActivity.this,
                                exception.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProfile();
    }
}
