package com.rofi.fodiinaja.menu_adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.rofi.fodiinaja.menu_item.MenuItem;
import com.rofi.fodiinaja.R;
import com.rofi.fodiinaja.deskripsi_makanan.DetailMakananActivity;

import java.util.List;

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.MenuViewHolder> {

    private List<MenuItem> menuList;

    public MenuAdapter(List<MenuItem> menuList) {
        this.menuList = menuList;
    }

    @NonNull
    @Override
    public MenuViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_menu_list, parent, false);
        return new MenuViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MenuViewHolder holder, int position) {
        MenuItem item = menuList.get(position);
        holder.tvNama.setText(item.getNama());
        holder.tvRingkasan.setText(item.getRingkasan()); // Menampilkan ringkasan
        holder.imgMenu.setImageResource(item.getGambarResId());

        holder.itemView.setOnClickListener(v -> {
            Context context = holder.itemView.getContext();
            Intent intent = new Intent(context, DetailMakananActivity.class);

            // Mengirim data untuk halaman detail
            intent.putExtra("NAMA_MAKANAN", item.getNama());
            intent.putExtra("GAMBAR_MAKANAN", item.getGambarResId());
            intent.putExtra("DESKRIPSI_DETAIL", item.getDeskripsiDetail()); // Mengirim deskripsi detail

            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return menuList.size();
    }

    public void filterList(List<MenuItem> filteredList) {
        menuList = filteredList;
        notifyDataSetChanged();
    }

    public static class MenuViewHolder extends RecyclerView.ViewHolder {
        ImageView imgMenu;
        TextView tvNama, tvRingkasan; // Mengganti tvHarga menjadi tvRingkasan

        public MenuViewHolder(@NonNull View itemView) {
            super(itemView);
            imgMenu = itemView.findViewById(R.id.img_menu_item);
            tvNama = itemView.findViewById(R.id.tv_menu_name);
            tvRingkasan = itemView.findViewById(R.id.tv_menu_summary); // Menggunakan ID baru
        }
    }
}
