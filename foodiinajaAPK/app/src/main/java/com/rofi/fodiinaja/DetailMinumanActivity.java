package com.rofi.fodiinaja;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailMinumanActivity extends AppCompatActivity {

    ImageView imgDetailMinuman, btnFavorite;
    TextView tvNamaMinuman, tvDeskripsiMinuman, tvRating;

    boolean isFavorited = false;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail_minuman);

        // Inisialisasi view
        imgDetailMinuman = findViewById(R.id.imgDetailMinuman);
        btnFavorite = findViewById(R.id.btnFavorite);
        tvNamaMinuman = findViewById(R.id.tvNamaMinuman);
        tvDeskripsiMinuman = findViewById(R.id.tvDeskripsiMinuman);
        tvRating = findViewById(R.id.tvRating);

        // Ambil data dari Intent
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            int gambar = extras.getInt("gambar", R.drawable.air_putih);
            String nama = extras.getString("nama", "Nama Minuman");
            String deskripsi = extras.getString("deskripsi", "Deskripsi belum tersedia.");
            String rating = extras.getString("rating", "⭐⭐⭐⭐ (4.0)");

            imgDetailMinuman.setImageResource(gambar);
            tvNamaMinuman.setText(nama);
            tvDeskripsiMinuman.setText(deskripsi);
            tvRating.setText(rating);
        }

        // Tombol favorit
        btnFavorite.setOnClickListener(v -> {
            isFavorited = !isFavorited;
            updateFavoriteIcon();
            Toast.makeText(this,
                    isFavorited ? "Ditambahkan ke Favorit" : "Dihapus dari Favorit",
                    Toast.LENGTH_SHORT).show();
        });
    }
    private void updateFavoriteIcon() {
        if (isFavorited) {
            btnFavorite.setImageResource(R.drawable.favorite1); // ikon favorit aktif
        } else {
            btnFavorite.setImageResource(R.drawable.favorite); // ikon favorit kosong
        }
    }
}


