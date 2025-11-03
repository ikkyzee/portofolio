package com.rofi.fodiinaja;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.style.UnderlineSpan;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.text.SpannableString;
import android.text.Spanned;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterActivity extends AppCompatActivity {

    EditText etUsername, etPassword, etConfirmPassword;
    Button btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.confirm_pass);
        btnRegister = findViewById(R.id.btnRegister);
        TextView tvToLogin = findViewById(R.id.tvToLogin);

        // Buat kata "Login" menjadi bergaris bawah
        SpannableString styledText = new SpannableString("Sudah punya akun? Login");
        UnderlineSpan underlineSpan = new UnderlineSpan();
        styledText.setSpan(underlineSpan, 19, styledText.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        tvToLogin.setText(styledText);

        tvToLogin.setOnClickListener(v -> {
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });

        btnRegister.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            boolean valid = true;

            if (username.isEmpty()) {
                etUsername.setError("Isi username Anda");
                etUsername.requestFocus();
                valid = false;
            }

            if (password.isEmpty()) {
                etPassword.setError("Isi password Anda");
                etPassword.requestFocus();
                valid = false;
            }

            if (confirmPassword.isEmpty()) {
                etConfirmPassword.setError("Konfirmasi password Anda");
                etConfirmPassword.requestFocus();
                valid = false;
            }

            if (!password.equals(confirmPassword)) {
                etConfirmPassword.setError("Password tidak sama");
                etConfirmPassword.requestFocus();
                valid = false;

            }
            if (valid) {
                // Simpan ke SharedPreferences
                SharedPreferences prefs = getSharedPreferences("user_account", MODE_PRIVATE);
                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("registered_username", username);
                editor.putString("registered_password", password);
                editor.apply();

                Toast.makeText(this, "Registrasi berhasil", Toast.LENGTH_SHORT).show();
            }
        });
      }
}
