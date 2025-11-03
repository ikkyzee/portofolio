package com.rofi.fodiinaja.deskripsi_makanan;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.rofi.fodiinaja.R;

public class DetailMakananActivity extends AppCompatActivity {

    private ImageView imgDetailMakanan;
    private TextView tvNamaMakanan, tvHargaMakanan, tvDeskripsiMakanan, tvRating;
    private ImageButton btnKembali;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_makanan);

        imgDetailMakanan = findViewById(R.id.imgDetailMakanan);
        tvNamaMakanan = findViewById(R.id.tvNamaMakanan);
        tvHargaMakanan = findViewById(R.id.tvHargaMakanan);
        tvDeskripsiMakanan = findViewById(R.id.tvDeskripsiMakanan);
        tvRating = findViewById(R.id.tvRating);
        btnKembali = findViewById(R.id.btnKembali);

        // Mengambil data yang dikirim dari Adapter
        String nama = getIntent().getStringExtra("NAMA_MAKANAN");
        String deskripsiDetail = getIntent().getStringExtra("DESKRIPSI_DETAIL");
        int gambarResId = getIntent().getIntExtra("GAMBAR_MAKANAN", 0);

        // Menampilkan data ke view
        tvNamaMakanan.setText(nama);
        tvDeskripsiMakanan.setText(deskripsiDetail);
        if (gambarResId != 0) {
            imgDetailMakanan.setImageResource(gambarResId);
        }

        // Menyembunyikan TextView untuk harga dan rating karena tidak digunakan
        tvHargaMakanan.setVisibility(View.GONE);
        tvRating.setVisibility(View.GONE);

        btnKembali.setOnClickListener(v -> finish());
    }
}
