package com.rofi.fodiinaja;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin;
    TextView tvToRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

// Inisialisasi
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvToRegister = findViewById(R.id.tvToRegister);
        Animation shake = AnimationUtils.loadAnimation(this, R.anim.shake);

        // Membuat teks "Register" bergaris bawah
        String text = "Belum punya akun? Register";
        SpannableString spannableString = new SpannableString(text);
        int start = text.indexOf("Register");
        int end = start + "Register".length();
        spannableString.setSpan(new android.text.style.UnderlineSpan(), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        tvToRegister.setText(spannableString);

        // Klik ke halaman register
        tvToRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });

        // Tombol login
        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            boolean valid = true;

            if (username.isEmpty()) {
                etUsername.setError("Harap isi username");
                etUsername.startAnimation(shake);
                valid = false;
            }

            if (password.isEmpty()) {
                etPassword.setError("Harap isi password");
                etPassword.startAnimation(shake);
                valid = false;
            }

            if (!valid) {
                return; // Stop login kalau input kosong
            }
                SharedPreferences prefs = getSharedPreferences("user_account", MODE_PRIVATE);
                String savedUsername = prefs.getString("registered_username", "");
                String savedPassword = prefs.getString("registered_password", "");

                if (username.equals(savedUsername) && password.equals(savedPassword)) {
                    SharedPreferences sessionPrefs = getSharedPreferences("user_session", MODE_PRIVATE);
                    SharedPreferences.Editor editor = sessionPrefs.edit();
                    editor.putBoolean("isLoggedIn", true);
                    editor.putString("username", username);
                    editor.apply();

                    Toast.makeText(LoginActivity.this, "Login berhasil", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(LoginActivity.this, MainFragmentActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(LoginActivity.this, "Username atau Password salah", Toast.LENGTH_SHORT).show();
                }
        });
    }
}