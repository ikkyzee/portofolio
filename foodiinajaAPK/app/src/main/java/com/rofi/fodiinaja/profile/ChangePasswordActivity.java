package com.rofi.fodiinaja.profile;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.rofi.fodiinaja.R;
import com.rofi.fodiinaja.database_sql.DBHelper;

public class ChangePasswordActivity extends AppCompatActivity {

    private EditText etNewPassword, etConfirmPassword;
    private Button btnSimpan;
    private ImageButton btnKembali;
    private DBHelper dbHelper;
    private String currentUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_change_password);

        etNewPassword = findViewById(R.id.et_new_password);
        etConfirmPassword = findViewById(R.id.et_confirm_new_password);
        btnSimpan = findViewById(R.id.btn_simpan_password);
        btnKembali = findViewById(R.id.btn_kembali_password);
        dbHelper = new DBHelper(this);

        SharedPreferences sharedPreferences = getSharedPreferences("user_session", Context.MODE_PRIVATE);
        currentUsername = sharedPreferences.getString("CURRENT_USERNAME", null);

        btnKembali.setOnClickListener(v -> finish());

        btnSimpan.setOnClickListener(v -> {
            String newPassword = etNewPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            if (newPassword.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Password tidak boleh kosong", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!newPassword.equals(confirmPassword)) {
                Toast.makeText(this, "Password tidak cocok", Toast.LENGTH_SHORT).show();
                return;
            }

            // --- IMPLEMENTASI FUNGSI SIMPAN PASSWORD ---
            if (currentUsername != null) {
                boolean isUpdated = dbHelper.updatePassword(currentUsername, newPassword);
                if(isUpdated) {
                    Toast.makeText(this, "Password berhasil diperbarui", Toast.LENGTH_SHORT).show();
                    finish(); // Kembali ke halaman profil
                } else {
                    Toast.makeText(this, "Gagal memperbarui password", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "Sesi pengguna tidak ditemukan", Toast.LENGTH_LONG).show();
            }
        });
    }
}
