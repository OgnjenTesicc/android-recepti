package com.example.androidrecepti.ui.auth;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.androidrecepti.R;
import com.example.androidrecepti.data.remote.auth.AuthService;
import com.example.androidrecepti.data.remote.auth.FirebaseAuthCallback;

public class ChangePasswordActivity extends AppCompatActivity {

    private AuthService authService;

    private EditText currentPasswordEditText;
    private EditText newPasswordEditText;
    private EditText confirmPasswordEditText;
    private Button changePasswordButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_password);

        authService = new AuthService(this);

        currentPasswordEditText = findViewById(R.id.currentPasswordEditText);
        newPasswordEditText = findViewById(R.id.newPasswordEditText);
        confirmPasswordEditText = findViewById(R.id.confirmPasswordEditText);
        changePasswordButton = findViewById(R.id.changePasswordButton);

        changePasswordButton.setOnClickListener(v -> changePassword());
    }

    private void changePassword() {

        String currentPassword = currentPasswordEditText.getText().toString();
        String newPassword = newPasswordEditText.getText().toString();
        String confirmPassword = confirmPasswordEditText.getText().toString();

        if (currentPassword.isEmpty()
                || newPassword.isEmpty()
                || confirmPassword.isEmpty()) {
            Toast.makeText(this, "Popunite sva polja.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            Toast.makeText(this, "Lozinke se ne poklapaju.", Toast.LENGTH_SHORT).show();
            return;
        }

        changePasswordButton.setEnabled(false);

        authService.changePassword(currentPassword, newPassword, new FirebaseAuthCallback() {

            @Override
            public void onSuccess() {
                if (isFinishing() || isDestroyed()) {
                    return;
                }

                Toast.makeText(
                        ChangePasswordActivity.this,
                        "Lozinka je uspešno promenjena.",
                        Toast.LENGTH_LONG
                ).show();

                finish();
            }

            @Override
            public void onFailure(Exception exception) {
                if (isFinishing() || isDestroyed()) {
                    return;
                }

                changePasswordButton.setEnabled(true);

                Toast.makeText(
                        ChangePasswordActivity.this,
                        exception.getMessage(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }
}
