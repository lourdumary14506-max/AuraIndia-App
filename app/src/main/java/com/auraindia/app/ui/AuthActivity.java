package com.auraindia.app.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.auraindia.app.R;
import com.auraindia.app.data.repo.AuthRepository;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class AuthActivity extends AppCompatActivity {

    private static final int MIN_PASSWORD = 6;

    private View loginSection;
    private View registerSection;
    private TextInputEditText inputLoginEmail;
    private TextInputEditText inputLoginPassword;
    private TextInputEditText inputRegName;
    private TextInputEditText inputRegEmail;
    private TextInputEditText inputRegPassword;
    private TextInputEditText inputRegConfirm;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (AuthRepository.getInstance(this).isLoggedIn()) {
            goMain();
            return;
        }
        setContentView(R.layout.activity_auth);

        loginSection = findViewById(R.id.loginSection);
        registerSection = findViewById(R.id.registerSection);
        inputLoginEmail = findViewById(R.id.inputLoginEmail);
        inputLoginPassword = findViewById(R.id.inputLoginPassword);
        inputRegName = findViewById(R.id.inputRegName);
        inputRegEmail = findViewById(R.id.inputRegEmail);
        inputRegPassword = findViewById(R.id.inputRegPassword);
        inputRegConfirm = findViewById(R.id.inputRegConfirm);

        MaterialButton btnLogin = findViewById(R.id.btnLogin);
        MaterialButton btnRegister = findViewById(R.id.btnRegister);
        findViewById(R.id.linkToRegister).setOnClickListener(v -> showRegister(true));
        findViewById(R.id.linkToLogin).setOnClickListener(v -> showRegister(false));

        btnLogin.setOnClickListener(v -> attemptLogin());
        btnRegister.setOnClickListener(v -> attemptRegister());
    }

    private void showRegister(boolean register) {
        loginSection.setVisibility(register ? View.GONE : View.VISIBLE);
        registerSection.setVisibility(register ? View.VISIBLE : View.GONE);
    }

    private void attemptLogin() {
        String email = textOf(inputLoginEmail);
        String password = textOf(inputLoginPassword);
        clearErrors();
        if (!validateEmailField(inputLoginEmail, email)) {
            return;
        }
        if (password.length() < MIN_PASSWORD) {
            inputLoginPassword.setError(getString(R.string.auth_password_short));
            return;
        }
        AuthRepository.getInstance(this).login(email, password, new AuthRepository.AuthCallback() {
            @Override
            public void onSuccess() {
                goMain();
            }

            @Override
            public void onError(@NonNull String message) {
                Toast.makeText(AuthActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void attemptRegister() {
        String name = textOf(inputRegName);
        String email = textOf(inputRegEmail);
        String password = textOf(inputRegPassword);
        String confirm = textOf(inputRegConfirm);
        clearRegisterErrors();
        if (TextUtils.isEmpty(name)) {
            inputRegName.setError(getString(R.string.auth_name_required));
            return;
        }
        if (!validateEmailField(inputRegEmail, email)) {
            return;
        }
        if (password.length() < MIN_PASSWORD) {
            inputRegPassword.setError(getString(R.string.auth_password_short));
            return;
        }
        if (!password.equals(confirm)) {
            inputRegConfirm.setError(getString(R.string.auth_password_mismatch));
            return;
        }
        AuthRepository.getInstance(this).register(name, email, password, new AuthRepository.AuthCallback() {
            @Override
            public void onSuccess() {
                Toast.makeText(AuthActivity.this, R.string.auth_register_success, Toast.LENGTH_SHORT).show();
                goMain();
            }

            @Override
            public void onError(@NonNull String message) {
                Toast.makeText(AuthActivity.this, message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private boolean validateEmailField(TextInputEditText field, String email) {
        if (TextUtils.isEmpty(email)) {
            field.setError(getString(R.string.auth_email_required));
            return false;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            field.setError(getString(R.string.auth_email_invalid));
            return false;
        }
        return true;
    }

    private void clearErrors() {
        inputLoginEmail.setError(null);
        inputLoginPassword.setError(null);
    }

    private void clearRegisterErrors() {
        inputRegName.setError(null);
        inputRegEmail.setError(null);
        inputRegPassword.setError(null);
        inputRegConfirm.setError(null);
    }

    @NonNull
    private static String textOf(TextInputEditText field) {
        CharSequence cs = field.getText();
        return cs != null ? cs.toString().trim() : "";
    }

    private void goMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }
}
