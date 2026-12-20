package com.example.androidrecepti.ui.admin;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.androidrecepti.data.remote.auth.AuthService;
import com.example.androidrecepti.data.remote.auth.FirebaseAuthCallback;
import com.example.androidrecepti.data.remote.firestore.FirestoreUserManager;
import com.example.androidrecepti.data.remote.firestore.FirestorePublicProfilesCallback;
import com.example.androidrecepti.data.remote.firestore.UserRoleCallback;
import com.example.androidrecepti.domain.model.PublicProfile;
import com.example.androidrecepti.domain.model.UserRole;

import java.util.List;

public class AdminUsersActivity extends AppCompatActivity {

    private AuthService authService;
    private FirestoreUserManager firestoreUserManager;
    private LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        authService = new AuthService(this);
        firestoreUserManager = new FirestoreUserManager();

        ScrollView scrollView = new ScrollView(this);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(24, 48, 24, 24);

        scrollView.addView(layout);
        setContentView(scrollView);

        checkAccess();
    }

    private void checkAccess() {

        authService.getCurrentUserRole(new UserRoleCallback() {

            @Override
            public void onSuccess(UserRole role) {

                if (role == UserRole.ADMIN) {
                    loadUsers();
                } else {
                    denyAccess();
                }
            }

            @Override
            public void onFailure(Exception exception) {
                denyAccess();
            }
        });
    }

    private void denyAccess() {

        Toast.makeText(this,
                "Nemate administratorska ovlašćenja.",
                Toast.LENGTH_SHORT).show();

        finish();
    }

    private void loadUsers() {

        firestoreUserManager.getPublicProfiles(
                new FirestorePublicProfilesCallback() {

                    @Override
                    public void onSuccess(List<PublicProfile> profiles) {
                        displayUsers(profiles);
                    }

                    @Override
                    public void onFailure(Exception exception) {

                        Toast.makeText(AdminUsersActivity.this,
                                exception.getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }

    private void displayUsers(List<PublicProfile> profiles) {

        layout.removeAllViews();

        TextView title = new TextView(this);
        title.setText("Upravljanje korisnicima");
        title.setTextSize(24);

        layout.addView(title);

        for (PublicProfile profile : profiles) {

            if (profile.getId().equals(
                    authService.getCurrentUserId())) {
                continue;
            }

            TextView username = new TextView(this);
            username.setText(profile.getUsername());
            username.setTextSize(18);

            Button promoteButton = new Button(this);
            promoteButton.setText("Dodeli ADMIN ulogu");

            promoteButton.setOnClickListener(v ->
                    confirmPromotion(profile, promoteButton));

            layout.addView(username);
            layout.addView(promoteButton);
        }
    }

    private void confirmPromotion(
            PublicProfile profile,
            Button button) {

        new AlertDialog.Builder(this)
                .setTitle("Potvrda")
                .setMessage("Dodeliti administratorsku ulogu korisniku "
                        + profile.getUsername() + "?")
                .setNegativeButton("Otkaži", null)
                .setPositiveButton("Potvrdi", (dialog, which) ->
                        promoteUser(profile, button))
                .show();
    }

    private void promoteUser(
            PublicProfile profile,
            Button button) {

        button.setEnabled(false);

        firestoreUserManager.promoteToAdmin(
                profile.getId(),
                new FirebaseAuthCallback() {

                    @Override
                    public void onSuccess() {

                        button.setText("ADMIN uloga dodeljena");

                        Toast.makeText(AdminUsersActivity.this,
                                "Uloga je uspešno dodeljena.",
                                Toast.LENGTH_SHORT).show();
                    }

                    @Override
                    public void onFailure(Exception exception) {

                        button.setEnabled(true);

                        Toast.makeText(AdminUsersActivity.this,
                                exception.getMessage(),
                                Toast.LENGTH_LONG).show();
                    }
                });
    }
}