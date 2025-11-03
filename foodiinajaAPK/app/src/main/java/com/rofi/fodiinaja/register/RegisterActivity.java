package com.rofi.fodiinaja.register;

import android.content.Intent;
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

import com.rofi.fodiinaja.R;
import com.rofi.fodiinaja.database_sql.DBHelper;
import com.rofi.fodiinaja.login.LoginActivity;

public class RegisterActivity extends AppCompatActivity {

    EditText etUsername, etPassword, etConfirmPassword;
    Button btnRegister;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.confirm_pass);
        btnRegister = findViewById(R.id.btnRegister);
        dbHelper = new DBHelper(this); // Inisialisasi DB Helper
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
                boolean success = dbHelper.registerUser(username, password);

                if (success) {
                    Toast.makeText(this, "Registrasi berhasil", Toast.LENGTH_SHORT).show();
                    startActivity(new Intent(this, LoginActivity.class));
                    finish();
                } else {
                    Toast.makeText(this, "Username sudah terdaftar", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
