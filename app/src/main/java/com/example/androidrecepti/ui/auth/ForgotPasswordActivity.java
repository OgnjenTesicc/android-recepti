package com.example.androidrecepti.ui.auth;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.androidrecepti.R;
import com.example.androidrecepti.data.remote.auth.AuthService;
import com.example.androidrecepti.data.remote.auth.FirebaseAuthCallback;

public class ForgotPasswordActivity extends AppCompatActivity {

    private AuthService authService;

    private EditText emailEditText;
    private Button resetPasswordButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        authService = new AuthService(this);

        emailEditText = findViewById(R.id.resetEmailEditText);
        resetPasswordButton = findViewById(R.id.resetPasswordButton);

        resetPasswordButton.setOnClickListener(v -> resetPassword());
    }

    private void resetPassword() {

        String email = emailEditText.getText().toString().trim();

        resetPasswordButton.setEnabled(false);

        authService.resetPassword(email, new FirebaseAuthCallback() {

            @Override
            public void onSuccess() {

                resetPasswordButton.setEnabled(true);

                Toast.makeText(
                        ForgotPasswordActivity.this,
                        "Email za promenu lozinke je poslat.",
                        Toast.LENGTH_LONG
                ).show();

                finish();
            }

            @Override
            public void onFailure(Exception exception) {

                resetPasswordButton.setEnabled(true);

                Toast.makeText(
                        ForgotPasswordActivity.this,
                        exception.getMessage(),
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }
}
