package com.rofi.fodiinaja.splash_screen;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.rofi.fodiinaja.R;
import com.rofi.fodiinaja.home_activity.HomeActivity;

// SplashScreenActivity adalah activity yang pertama kali muncul saat aplikasi dibuka.
public class SplashScreenActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // EdgeToEdge.enable(this); // Mengaktifkan tampilan layar penuh (opsional)
        setContentView(R.layout.activity_splash_screen); // Menghubungkan activity ini dengan layout XML-nya.

        // Menghubungkan variabel 'logo' dengan komponen ImageView dari layout.
        ImageView logo = findViewById(R.id.imageView2);

        // Memuat animasi 'fade_zoom' dari folder res/anim.
        Animation anim = AnimationUtils.loadAnimation(this, R.anim.fade_zoom);

        // Memulai animasi pada gambar logo.
        logo.startAnimation(anim);

        // Handler digunakan untuk menunda eksekusi kode.
        // Ini akan membuat splash screen tampil selama durasi tertentu sebelum pindah.
        new Handler().postDelayed(() -> {
            // Membuat Intent untuk berpindah dari SplashScreenActivity ke HomeActivity.
            Intent intent = new Intent(SplashScreenActivity.this, HomeActivity.class);

            // Memulai activity berikutnya.
            startActivity(intent);

            // Menutup SplashScreenActivity agar tidak bisa kembali ke sini dengan tombol back.
            finish();
        }, 3000); // Waktu tunda diatur ke 3000 milidetik (3 detik).
    }
}
