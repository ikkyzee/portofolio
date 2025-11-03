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

public class EditProfileActivity extends AppCompatActivity {

    private EditText etUsername;
    private Button btnSimpan;
    private ImageButton btnKembali;
    private DBHelper dbHelper;
    private String currentUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        etUsername = findViewById(R.id.et_edit_username);
        btnSimpan = findViewById(R.id.btn_simpan_profil);
        btnKembali = findViewById(R.id.btn_kembali_edit);
        dbHelper = new DBHelper(this);

        SharedPreferences sharedPreferences = getSharedPreferences("user_session", Context.MODE_PRIVATE);
        currentUsername = sharedPreferences.getString("CURRENT_USERNAME", null);

        if (currentUsername != null) {
            etUsername.setText(currentUsername);
        }

        btnKembali.setOnClickListener(v -> finish());

        btnSimpan.setOnClickListener(v -> {
            String newUsername = etUsername.getText().toString().trim();
            if (newUsername.isEmpty()) {
                Toast.makeText(this, "Username tidak boleh kosong", Toast.LENGTH_SHORT).show();
                return;
            }

            // --- IMPLEMENTASI FUNGSI SIMPAN USERNAME ---
            boolean isUpdated = dbHelper.updateUsername(currentUsername, newUsername);
            if(isUpdated) {
                // Perbarui juga username di SharedPreferences agar sesi tetap konsisten
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString("CURRENT_USERNAME", newUsername);
                editor.apply();

                Toast.makeText(this, "Username berhasil diperbarui", Toast.LENGTH_SHORT).show();
                finish(); // Kembali ke halaman profil
            } else {
                Toast.makeText(this, "Gagal memperbarui username", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
