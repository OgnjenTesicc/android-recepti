package com.example.androidrecepti;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import com.example.androidrecepti.data.remote.auth.AuthService;
import com.example.androidrecepti.data.remote.auth.FirebaseAuthCallback;
import android.content.Intent;
import com.example.androidrecepti.ui.auth.RegisterActivity;
import com.example.androidrecepti.ui.home.HomeActivity;
import com.example.androidrecepti.ui.auth.ForgotPasswordActivity;

public class MainActivity extends AppCompatActivity {

    private AuthService authService;
    private EditText usernameOrEmailEditText;
    private EditText passwordEditText;
    private Button loginButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top,
                    systemBars.right, systemBars.bottom);
            return insets;
        });

        authService = new AuthService(this);

        if (authService.isUserLoggedIn()) {
            openHomeScreen();
            return;
        }

        usernameOrEmailEditText = findViewById(R.id.usernameOrEmailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        loginButton = findViewById(R.id.loginButton);

        loginButton.setOnClickListener(v -> login());

        findViewById(R.id.registerTextView).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);
        });

        findViewById(R.id.forgotPasswordTextView).setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ForgotPasswordActivity.class);
            startActivity(intent);
        });
    }

    private void login() {

        String usernameOrEmail =
                usernameOrEmailEditText.getText().toString().trim();

        String password =
                passwordEditText.getText().toString();

        loginButton.setEnabled(false);

        authService.login(usernameOrEmail, password,
                new FirebaseAuthCallback() {

                    @Override
                    public void onSuccess() {

                        loginButton.setEnabled(true);

                        openHomeScreen();
                    }

                    @Override
                    public void onFailure(Exception exception) {

                        loginButton.setEnabled(true);

                        Toast.makeText(
                                MainActivity.this,
                                exception.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();
                    }
                });
    }

    private void openHomeScreen() {

        Intent intent = new Intent(MainActivity.this, HomeActivity.class);

        startActivity(intent);

        finish();
    }
}
