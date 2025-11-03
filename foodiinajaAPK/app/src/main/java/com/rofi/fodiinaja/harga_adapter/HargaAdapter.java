package com.rofi.fodiinaja.harga_adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rofi.fodiinaja.menu_item.MenuItem;
import com.rofi.fodiinaja.R;

import java.util.List;

public class HargaAdapter extends RecyclerView.Adapter<HargaAdapter.HargaViewHolder> {

    private List<MenuItem> itemList;

    public HargaAdapter(List<MenuItem> itemList) {
        this.itemList = itemList;
    }

    @NonNull
    @Override
    public HargaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_harga_list, parent, false);
        return new HargaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HargaViewHolder holder, int position) {
        MenuItem item = itemList.get(position);
        holder.tvNama.setText(item.getNama());
        holder.tvRating.setText(item.getRating()); // Menampilkan rating
        holder.tvHargaReguler.setText("Reguler: Rp " + item.getHargaReguler());
        holder.tvHargaSpesial.setText("Spesial: Rp " + item.getHargaSpecial());
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class HargaViewHolder extends RecyclerView.ViewHolder {
        TextView tvNama, tvHargaReguler, tvHargaSpesial, tvRating; // Tambahkan tvRating

        public HargaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNama = itemView.findViewById(R.id.tv_nama_item_harga);
            tvHargaReguler = itemView.findViewById(R.id.tv_harga_reguler);
            tvHargaSpesial = itemView.findViewById(R.id.tv_harga_spesial);
            tvRating = itemView.findViewById(R.id.tv_item_rating); // Hubungkan tvRating
        }
    }
}
