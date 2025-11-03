package com.rofi.fodiinaja.rekomendasi_adapter;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rofi.fodiinaja.R;
import com.rofi.fodiinaja.deskripsi_makanan.DetailMakananActivity;
import com.rofi.fodiinaja.rekomendasi_item.RekomendasiItem;

import java.util.ArrayList;

// Adapter adalah jembatan antara data (ArrayList<RekomendasiItem>) dan
// tampilan (RecyclerView). Tugasnya adalah mengambil setiap item data dan
// menampilkannya dalam sebuah layout item.
public class RekomendasiAdapter extends RecyclerView.Adapter<RekomendasiAdapter.ViewHolder> {

    // Variabel untuk menyimpan daftar item yang akan ditampilkan.
    private ArrayList<RekomendasiItem> itemList;

    // Constructor untuk menerima data (ArrayList) dari Fragment saat adapter dibuat.
    public RekomendasiAdapter(ArrayList<RekomendasiItem> itemList) {
        this.itemList = itemList;
    }

    // Metode ini dipanggil saat RecyclerView perlu membuat ViewHolder baru.
    // Di sinilah kita 'inflate' (membuat) layout untuk satu item dari file XML.
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Mengambil layout 'item_rekomendasi_card.xml' dan mengubahnya menjadi sebuah View.
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rekomendasi_card, parent, false);
        return new ViewHolder(view);
    }

    // Metode ini menghubungkan data dari posisi tertentu dalam 'itemList' ke
    // komponen UI di dalam ViewHolder.
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Mengambil item data pada posisi saat ini.
        RekomendasiItem item = itemList.get(position);

        // Menetapkan nama dan gambar dari item data ke TextView dan ImageView di ViewHolder.
        holder.tvNama.setText(item.getNama());
        holder.imgGambar.setImageResource(item.getGambar());

        // Menambahkan OnClickListener pada setiap item di dalam daftar.
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Membuat Intent untuk berpindah ke DetailMakananActivity.
                Intent intent = new Intent(v.getContext(), DetailMakananActivity.class);

                // Menambahkan data (nama, gambar, deskripsi) ke Intent agar bisa diterima
                // oleh DetailMakananActivity.
                intent.putExtra("NAMA_MAKANAN", item.getNama());
                intent.putExtra("GAMBAR_MAKANAN", item.getGambar());
                intent.putExtra("DESKRIPSI_DETAIL", item.getDeskripsi());

                // Memulai activity detail.
                v.getContext().startActivity(intent);
            }
        });
    }

    // Metode untuk memperbarui daftar item dengan data yang sudah difilter (untuk fungsi pencarian).
    public void filterList(ArrayList<RekomendasiItem> filteredList) {
        this.itemList = filteredList;
        notifyDataSetChanged(); // Memberi tahu RecyclerView untuk me-refresh tampilannya.
    }

    // Metode ini mengembalikan jumlah total item dalam 'itemList'.
    @Override
    public int getItemCount() {
        return itemList.size();
    }

    // ViewHolder adalah class inner yang menyimpan referensi ke komponen UI
    // untuk setiap item (misalnya, TextView dan ImageView). Ini meningkatkan performa
    // dengan menghindari pemanggilan findViewById() yang berulang.
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgGambar;
        TextView tvNama;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // Menghubungkan variabel dengan komponen dari layout 'item_rekomendasi_card.xml'.
            imgGambar = itemView.findViewById(R.id.img_rekomendasi);
            tvNama = itemView.findViewById(R.id.tv_nama_rekomendasi);
        }
    }
}
