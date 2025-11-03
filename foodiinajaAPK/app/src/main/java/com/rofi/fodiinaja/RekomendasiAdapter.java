package com.rofi.fodiinaja.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rofi.fodiinaja.R;
import com.rofi.fodiinaja.model.RekomendasiItem;

import java.util.ArrayList;

public class RekomendasiAdapter extends RecyclerView.Adapter<RekomendasiAdapter.ViewHolder> {

    private ArrayList<RekomendasiItem> itemList;

    // Constructor yang BENAR: hanya menerima satu argumen (ArrayList)
    public RekomendasiAdapter(ArrayList<RekomendasiItem> itemList) {
        this.itemList = itemList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_rekomendasi_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        RekomendasiItem item = itemList.get(position);

        holder.tvNama.setText(item.getNama());
        holder.imgGambar.setImageResource(item.getGambar());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(holder.itemView.getContext(), "Anda memilih: " + item.getNama(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgGambar;
        TextView tvNama;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgGambar = itemView.findViewById(R.id.img_rekomendasi);
            tvNama = itemView.findViewById(R.id.tv_nama_rekomendasi);
        }
    }
}
