package com.rofi.fodiinaja.login;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.rofi.fodiinaja.main_fragment.MainFragmentActivity;
import com.rofi.fodiinaja.R;
import com.rofi.fodiinaja.register.RegisterActivity;
import com.rofi.fodiinaja.database_sql.DBHelper;

public class LoginActivity extends AppCompatActivity {

    EditText etUsername, etPassword;
    Button btnLogin;
    TextView tvToRegister;
    DBHelper dbHelper;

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
        dbHelper = new DBHelper(this);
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

            if (valid) {
                // Jika input valid, cek ke database
                if (dbHelper.checkLogin(username, password)) {
                    // --- PERBAIKAN UTAMA DI SINI ---
                    // 1. Simpan username yang berhasil login ke SharedPreferences
                    SharedPreferences sharedPreferences = getSharedPreferences("user_session", Context.MODE_PRIVATE);
                    SharedPreferences.Editor editor = sharedPreferences.edit();
                    editor.putString("CURRENT_USERNAME", username);
                    editor.apply();

                    // 2. Pindah ke halaman utama
                    Intent intent = new Intent(LoginActivity.this, MainFragmentActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(this, "Username atau Password salah", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
