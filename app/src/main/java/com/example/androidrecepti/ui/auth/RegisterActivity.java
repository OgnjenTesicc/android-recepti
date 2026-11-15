package com.example.androidrecepti.ui.auth;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.androidrecepti.R;
import com.example.androidrecepti.data.remote.auth.AuthService;
import com.example.androidrecepti.data.remote.auth.FirebaseAuthCallback;

public class RegisterActivity extends AppCompatActivity {

    private AuthService authService;
    private EditText usernameEditText;
    private EditText emailEditText;
    private EditText passwordEditText;
    private EditText regionEditText;
    private EditText bioEditText;
    private Button registerButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        authService = new AuthService(this);

        usernameEditText = findViewById(R.id.usernameEditText);
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.registerPasswordEditText);
        regionEditText = findViewById(R.id.regionEditText);
        bioEditText = findViewById(R.id.bioEditText);
        registerButton = findViewById(R.id.registerButton);

        registerButton.setOnClickListener(v -> register());
    }

    private void register() {

        String username = usernameEditText.getText().toString().trim();
        String email = emailEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString();
        String region = regionEditText.getText().toString().trim();
        String bio = bioEditText.getText().toString().trim();

        registerButton.setEnabled(false);

        authService.register(
                username,
                email,
                password,
                region,
                bio,
                new FirebaseAuthCallback() {

                    @Override
                    public void onSuccess() {

                        registerButton.setEnabled(true);

                        Toast.makeText(
                                RegisterActivity.this,
                                "Registracija je uspešna! Proverite email radi aktivacije naloga.",
                                Toast.LENGTH_LONG
                        ).show();

                        finish();
                    }

                    @Override
                    public void onFailure(Exception exception) {

                        registerButton.setEnabled(true);

                        Toast.makeText(
                                RegisterActivity.this,
                                exception.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                }
        );
    }
}
