
package com.example.androidrecepti.ui.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.androidrecepti.MainActivity;
import com.example.androidrecepti.data.remote.auth.AuthService;
import com.example.androidrecepti.ui.auth.ChangePasswordActivity;
import com.example.androidrecepti.ui.profile.ProfileActivity;
import android.util.Log;
import com.example.androidrecepti.data.remote.auth.FirebaseAuthCallback;

public class HomeActivity extends AppCompatActivity {

    private AuthService authService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        authService = new AuthService(this);

        authService.ensureCurrentPublicProfile(
                new FirebaseAuthCallback() {

                    @Override
                    public void onSuccess() {
                        Log.d("HomeActivity", "Public profile is available.");
                    }

                    @Override
                    public void onFailure(Exception exception) {
                        Log.w("HomeActivity",
                                "Public profile synchronization failed.",
                                exception);
                    }
                }
        );

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(24, 24, 24, 24);

        TextView textView = new TextView(this);
        textView.setText("Uspešno ste prijavljeni!");
        textView.setTextSize(24);
        textView.setGravity(Gravity.CENTER);

        Button logoutButton = new Button(this);
        logoutButton.setText("Odjavi se");

        Button changePasswordButton = new Button(this);
        changePasswordButton.setText("Promeni lozinku");

        Button profileButton = new Button(this);
        profileButton.setText("Moj profil");

        layout.addView(textView);
        layout.addView(profileButton);
        layout.addView(changePasswordButton);
        layout.addView(logoutButton);

        setContentView(layout);

        logoutButton.setOnClickListener(v -> logout());

        changePasswordButton.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, ChangePasswordActivity.class);
            startActivity(intent);
        });

        profileButton.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, ProfileActivity.class);
            startActivity(intent);
        });
    }

    private void logout() {

        authService.logout();

        Intent intent = new Intent(HomeActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

        startActivity(intent);
        finish();
    }
}
