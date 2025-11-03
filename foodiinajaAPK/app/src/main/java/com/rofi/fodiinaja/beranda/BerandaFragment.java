package com.rofi.fodiinaja.beranda;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.rofi.fodiinaja.database_sql.DBHelper;
import com.rofi.fodiinaja.login.LoginActivity;
import com.rofi.fodiinaja.R;
import com.rofi.fodiinaja.profile.ProfileFragment;
import com.rofi.fodiinaja.rekomendasi_adapter.RekomendasiAdapter;
import com.rofi.fodiinaja.rekomendasi_item.RekomendasiItem;

import java.util.ArrayList;

public class BerandaFragment extends Fragment {

    private RecyclerView rvMakanan, rvMinuman;
    private TextView tvMakananFavorit, tvMinumanFavorit;
    private RekomendasiAdapter makananAdapter;
    private RekomendasiAdapter minumanAdapter;
    private ArrayList<RekomendasiItem> daftarMakanan;
    private ArrayList<RekomendasiItem> daftarMinuman;
    private String username;
    private ImageButton btnUserProfile;
    private ImageButton btnLogout; // Deklarasi tombol logout
    private EditText etSearch;
    private DBHelper dbHelper;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_beranda, container, false);

        // Inisialisasi semua view
        rvMakanan = view.findViewById(R.id.rv_makanan_favorit);
        rvMinuman = view.findViewById(R.id.rv_minuman_favorit);
        tvMakananFavorit = view.findViewById(R.id.tv_makanan_favorit);
        tvMinumanFavorit = view.findViewById(R.id.tv_minuman_favorit);
        btnLogout = view.findViewById(R.id.btn_logout); // Menghubungkan tombol dari layout
        etSearch = view.findViewById(R.id.et_search);
        btnUserProfile = view.findViewById(R.id.btn_user_profile);
        dbHelper = new DBHelper(getActivity());

        // Mengubah OnClickListener untuk membuka ProfileFragment
        btnUserProfile.setOnClickListener(v -> {
            // Membuat instance dari ProfileFragment
            ProfileFragment profileFragment = new ProfileFragment();

            // Memulai transaksi untuk mengganti fragment saat ini dengan ProfileFragment
            FragmentManager fragmentManager = getParentFragmentManager();
            FragmentTransaction transaction = fragmentManager.beginTransaction();
            transaction.replace(R.id.fragment_container, profileFragment);
            transaction.addToBackStack(null); // Agar pengguna bisa kembali ke Beranda
            transaction.commit();
        });

        // Mengatur RecyclerView
        setupRecyclerViews();

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                filterData(s.toString());
            }
        });

        // --- FUNGSI LOGOUT ---
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                new AlertDialog.Builder(getContext())
                        .setTitle("Konfirmasi Keluar")
                        .setMessage("Apakah kamu yakin ingin keluar dari akun ini?")
                        .setPositiveButton("Ya", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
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
                        })
                        .setNegativeButton("Batal", null)
                        .show();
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
        daftarMakanan.add(new RekomendasiItem("Mie Ayam", R.drawable.mieayam, "Mie Ayam adalah hidangan khas Indonesia yang terbuat dari mie gandum yang dibumbui dengan topping ayam potong dadu. Hidangan ini sangat populer dan dapat ditemukan di seluruh negeri. Paling nikmat disantap saat makan siang."));
        daftarMakanan.add(new RekomendasiItem("Bakso Sapi", R.drawable.baksosapi, "Bakso adalah bola daging yang umumnya terbuat dari daging sapi giling, disajikan dalam kuah kaldu bening dengan mie, bihun, dan sayuran, bakso menjadi makanan penghangat yang sempurna."));
        daftarMakanan.add(new RekomendasiItem("Nasi Goreng", R.drawable.nasigoreng, "Dianggap sebagai salah satu hidangan nasional Indonesia, Nasi Goreng adalah nasi yang digoreng dengan bumbu khas seperti bawang, cabai, dan kecap manis. Cocok dinikmati kapan saja."));
        daftarMakanan.add(new RekomendasiItem("Sate Ayam", R.drawable.sateayam, "Sate adalah hidangan daging yang ditusuk dan dibakar di atas arang. Sate Ayam disajikan dengan saus kacang yang kaya rasa, lontong, dan irisan bawang merah. Hidangan ini sangat cocok untuk acara kumpul-kumpul."));
        daftarMakanan.add(new RekomendasiItem("Rendang", R.drawable.rendang, "Rendang adalah Berasal dari Minangkabau, Rendang adalah hidangan daging sapi yang dimasak perlahan dalam santan dan rempah-rempah hingga bumbunya meresap sempurna. Kelezatannya yang mendunia membuatnya cocok disantap pada acara-acara istimewa."));
    }

    private void prepareDataMinuman() {
        daftarMinuman.add(new RekomendasiItem("Es Kelapa Muda", R.drawable.eskelapa, "Minuman alami yang sangat menyegarkan, terutama saat cuaca panas. Terdiri dari air kelapa murni dan serutan daging kelapa muda."));
        daftarMinuman.add(new RekomendasiItem("Bandrek", R.drawable.bandrek, "Minuman tradisional Sunda yang terbuat dari jahe, gula aren, dan rempah-rempah lainnya seperti serai dan kayu manis, cocok untuk menghangatkan tubuh di kala cuaca dingin."));
        daftarMinuman.add(new RekomendasiItem("Es Teh Manis", R.drawable.estehmanis, "Minuman klasik yang cocok untuk segala suasana, terbuat dari seduhan teh berkualitas dengan tambahan gula. Sederhana namun selalu menjadi favorit."));
        daftarMinuman.add(new RekomendasiItem("Kopi Panas", R.drawable.kopipanas, "Kopi hitam klasik yang diseduh dari biji kopi pilihan, memberikan semangat dan energi untuk aktivitas Anda. Aroma dan rasanya yang kuat siap membangunkan Anda."));
        daftarMinuman.add(new RekomendasiItem("Es Jeruk", R.drawable.esjeruk, "Minuman sederhana yang dibuat dari perasan buah jeruk segar, air, dan es batu. Sangat kaya akan Vitamin C dan menyegarkan di hari yang panas."));
    }
    private void filterData(String query) {
        ArrayList<RekomendasiItem> filteredMakanan = new ArrayList<>();
        ArrayList<RekomendasiItem> filteredMinuman = new ArrayList<>();
        for (RekomendasiItem item : daftarMakanan) {
            if (item.getNama().toLowerCase().contains(query.toLowerCase())) {
                filteredMakanan.add(item);
            }
        }
        for (RekomendasiItem item : daftarMinuman) {
            if (item.getNama().toLowerCase().contains(query.toLowerCase())) {
                filteredMinuman.add(item);
            }
        }

        // Tampilkan/sembunyikan berdasarkan hasil pencarian
        if (filteredMakanan.isEmpty()) {
            rvMakanan.setVisibility(View.GONE);
            tvMakananFavorit.setVisibility(View.GONE);
        } else {
            rvMakanan.setVisibility(View.VISIBLE);
            tvMakananFavorit.setVisibility(View.VISIBLE);
        }

        if (filteredMinuman.isEmpty()) {
            rvMinuman.setVisibility(View.GONE);
            tvMinumanFavorit.setVisibility(View.GONE);
        } else {
            rvMinuman.setVisibility(View.VISIBLE);
            tvMinumanFavorit.setVisibility(View.VISIBLE);
        }
        makananAdapter.filterList(filteredMakanan);
        minumanAdapter.filterList(filteredMinuman);
    }
}
