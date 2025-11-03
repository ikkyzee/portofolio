package com.rofi.fodiinaja;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.rofi.fodiinaja.adapter.RekomendasiAdapter;
import com.rofi.fodiinaja.model.RekomendasiItem;

import java.util.ArrayList;

public class BerandaFragment extends Fragment {

    private RecyclerView rvMakanan, rvMinuman;
    private RekomendasiAdapter makananAdapter;
    private RekomendasiAdapter minumanAdapter;
    private ArrayList<RekomendasiItem> daftarMakanan;
    private ArrayList<RekomendasiItem> daftarMinuman;
    private ImageButton btnLogout; // Deklarasi tombol logout

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_beranda, container, false);

        // Inisialisasi semua view
        rvMakanan = view.findViewById(R.id.rv_makanan_favorit);
        rvMinuman = view.findViewById(R.id.rv_minuman_favorit);
        btnLogout = view.findViewById(R.id.btn_logout); // Menghubungkan tombol dari layout

        // Mengatur RecyclerView
        setupRecyclerViews();

        // --- FUNGSI LOGOUT DITAMBAHKAN DI SINI ---
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Buat Intent untuk pindah ke LoginActivity
                // Ganti LoginActivity.class jika nama activity login Anda berbeda
                Intent intent = new Intent(getActivity(), LoginActivity.class);

                // Flag ini akan menghapus semua activity sebelumnya dari tumpukan (stack)
                // sehingga pengguna tidak bisa kembali ke halaman utama dengan tombol back
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

                startActivity(intent);

                // Menutup activity saat ini (MainFragmentActivity)
                if (getActivity() != null) {
                    getActivity().finish();
                }
            }
        });

        return view;
    }

    private void setupRecyclerViews() {
        // Setup untuk Makanan
        daftarMakanan = new ArrayList<>();
        prepareDataMakanan();
        makananAdapter = new RekomendasiAdapter(daftarMakanan);
        rvMakanan.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rvMakanan.setAdapter(makananAdapter);

        // Setup untuk Minuman
        daftarMinuman = new ArrayList<>();
        prepareDataMinuman();
        minumanAdapter = new RekomendasiAdapter(daftarMinuman);
        rvMinuman.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rvMinuman.setAdapter(minumanAdapter);
    }

    private void prepareDataMakanan() {
        daftarMakanan.add(new RekomendasiItem("Mie Ayam", R.drawable.mie_ayam));
        daftarMakanan.add(new RekomendasiItem("Bakso Sapi", R.drawable.bakso_sapi));
        daftarMakanan.add(new RekomendasiItem("Nasi Goreng", R.drawable.nasi_goreng));
        daftarMakanan.add(new RekomendasiItem("Sate Ayam", R.drawable.sate_ayam));
    }

    private void prepareDataMinuman() {
        daftarMinuman.add(new RekomendasiItem("Air Putih", R.drawable.air_putih));
        daftarMinuman.add(new RekomendasiItem("Bandrek", R.drawable.bandrek));
        daftarMinuman.add(new RekomendasiItem("Es Teh Manis", R.drawable.es_teh_manis));
        daftarMinuman.add(new RekomendasiItem("Kopi Panas", R.drawable.kopi_panas));
    }
}
