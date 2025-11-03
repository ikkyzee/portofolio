package com.rofi.fodiinaja.main_fragment;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

// --- PERBAIKAN IMPORT ---
// Mengimpor Fragment dari package utama
import com.rofi.fodiinaja.makanan.MakananFragment;
import com.rofi.fodiinaja.minuman.MinumanFragment;
import com.rofi.fodiinaja.R;
import com.rofi.fodiinaja.aboutus.AboutUsFragment;
import com.rofi.fodiinaja.beranda.BerandaFragment;
import com.rofi.fodiinaja.informasi.InformasiFragment;

public class MainFragmentActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigation;
    private long backPressedTime; // Untuk mencatat waktu terakhir back ditekan
    private Toast backToast;      // Menampilkan toast


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_fragment);

        bottomNavigation = findViewById(R.id.bottom_navigation);

        // Cek apakah activity baru dimulai
        if (savedInstanceState == null) {
            // Ambil username dari intent login
            String username = getIntent().getStringExtra("nama_user");
            Log.d("MainFragmentActivity", "Username diterima dari LoginActivity: " + username);

            // Buat BerandaFragment dan kirim username lewat Bundle
            BerandaFragment berandaFragment = new BerandaFragment();
            Bundle bundle = new Bundle();
            bundle.putString("username", username);
            berandaFragment.setArguments(bundle);

        // Tampilkan BerandaFragment sebagai default saat pertama kali dibuka

            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container, new BerandaFragment())
                    .commit();
            // Sorot ikon Beranda di navigasi bawah
            bottomNavigation.setSelectedItemId(R.id.nav_beranda);
        }

        bottomNavigation.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @SuppressLint("NonConstantResourceId")
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment selectedFragment = null;

                int id = item.getItemId();

                // Tambahkan case untuk semua item menu
                if (id == R.id.nav_beranda) {
                    selectedFragment = new BerandaFragment();
                } else if (id == R.id.nav_makanan) {
                    selectedFragment = new MakananFragment();
                } else if (id == R.id.nav_minuman) {
                    selectedFragment = new MinumanFragment();
                } else if (id == R.id.nav_informasi) {
                    selectedFragment = new InformasiFragment();
                } else if (id == R.id.nav_aboutus) {
                    selectedFragment = new AboutUsFragment();
                }

                if (selectedFragment != null) {
                    getSupportFragmentManager().beginTransaction()
                            .replace(R.id.fragment_container, selectedFragment)
                            .commit();
                }

                return true;
            }
        });
    }

    // Fitur tekan 2x untuk keluar
    @Override
    public void onBackPressed() {
        if (backPressedTime + 2000 > System.currentTimeMillis()) {
            if (backToast != null) {
                backToast.cancel();
            }
            super.onBackPressed(); // Keluar dari aplikasi
            return;
        } else {
            backToast = Toast.makeText(this, "Tekan sekali lagi untuk keluar", Toast.LENGTH_SHORT);
            backToast.show();
        }

        backPressedTime = System.currentTimeMillis();
    }
}

