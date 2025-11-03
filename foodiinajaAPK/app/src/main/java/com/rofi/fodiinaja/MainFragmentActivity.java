package com.rofi.fodiinaja;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

// --- PERBAIKAN IMPORT ---
// Mengimpor Fragment dari package utama
import com.rofi.fodiinaja.BerandaFragment;
import com.rofi.fodiinaja.MakananFragment;
import com.rofi.fodiinaja.MinumanFragment;
import com.rofi.fodiinaja.InformasiFragment;
import com.rofi.fodiinaja.AboutUsFragment;

public class MainFragmentActivity extends AppCompatActivity {

    BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_fragment);

        bottomNavigation = findViewById(R.id.bottom_navigation);

        // Tampilkan BerandaFragment sebagai default saat pertama kali dibuka
        if (savedInstanceState == null) {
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
}
