package com.rofi.fodiinaja.minuman;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

// Import diaktifkan dan disesuaikan dengan struktur proyek Anda.
import com.rofi.fodiinaja.R;
import com.rofi.fodiinaja.menu_adapter.MenuAdapter;
import com.rofi.fodiinaja.menu_item.MenuItem;

public class MinumanFragment extends Fragment {

    private RecyclerView rvMinuman;
    private MenuAdapter menuAdapter;
    private List<MenuItem> menuList; // List ini akan menyimpan data asli yang tidak berubah
    private EditText etSearch;

    @SuppressLint("MissingInflatedId")
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        // Menggunakan layout fragment_minuman.xml
        View view = inflater.inflate(R.layout.fragment_minuman, container, false);

        // --- PERBAIKAN: Menggunakan ID yang benar untuk RecyclerView minuman ---
        rvMinuman = view.findViewById(R.id.rv_minuman_list);
        etSearch = view.findViewById(R.id.et_search_menu);

        // Mengatur RecyclerView dengan data awal
        setupRecyclerView();

        // Menambahkan listener pada kolom pencarian untuk memfilter data secara real-time
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // Tidak perlu diubah
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // Tidak perlu diubah
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Memanggil metode filter setelah pengguna selesai mengetik
                filter(s.toString());
            }
        });

        return view;
    }

    /**
     * Metode untuk memfilter daftar menu berdasarkan input teks.
     * @param text Teks yang diketikkan di kolom pencarian.
     */
    private void filter(String text) {
        // Membuat list baru untuk menampung hasil filter
        ArrayList<MenuItem> filteredList = new ArrayList<>();

        // Melakukan iterasi pada list menu asli
        for (MenuItem item : menuList) {
            // Memeriksa apakah nama item mengandung teks pencarian (tidak case-sensitive)
            if (item.getNama().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }

        // Memanggil metode filter di adapter
        menuAdapter.filterList(filteredList);
    }

    /**
     * Metode untuk melakukan setup awal RecyclerView.
     */
    private void setupRecyclerView() {
        // Inisialisasi list dan siapkan data
        menuList = new ArrayList<>();
        prepareDataMinuman();

        // Membuat dan mengatur adapter dengan data awal
        menuAdapter = new MenuAdapter(menuList);
        rvMinuman.setLayoutManager(new LinearLayoutManager(getContext()));
        rvMinuman.setAdapter(menuAdapter);
    }

    /**
     * Metode untuk menyiapkan data contoh (dummy data) untuk menu minuman.
     */
    private void prepareDataMinuman() {
        menuList.add(new MenuItem("Es Teh Manis", "5.000", "7.000", R.drawable.estehmanis, "Teh manis dingin yang menyegarkan.", "Minuman klasik yang cocok untuk segala suasana, terbuat dari seduhan teh berkualitas dengan tambahan gula. Sederhana namun selalu menjadi favorit.", "4.5"));
        menuList.add(new MenuItem("Kopi Panas", "6.000", "8.000", R.drawable.kopipanas, "Kopi hitam panas untuk memulai hari.", "Kopi hitam klasik yang diseduh dari biji kopi pilihan, memberikan semangat dan energi untuk aktivitas Anda. Aroma dan rasanya yang kuat siap membangunkan Anda.", "4.7"));
        menuList.add(new MenuItem("Bandrek", "10.000", "12.000", R.drawable.bandrek, "Minuman jahe hangat khas Sunda.", "Minuman tradisional Sunda yang terbuat dari jahe, gula aren, dan rempah-rempah lainnya seperti serai dan kayu manis, cocok untuk menghangatkan tubuh di kala cuaca dingin.", "4.8"));
        menuList.add(new MenuItem("Air Putih", "3.000", "3.000", R.drawable.airputih, "Air mineral murni yang menyehatkan.", "Air Putih adalah Pilihan paling sehat untuk menghilangkan dahaga dan menjaga hidrasi tubuh sepanjang hari. Murni dan menyegarkan tanpa tambahan apapun.", "5.0"));

        // 20 Item Minuman Baru
        menuList.add(new MenuItem("Es Jeruk", "8.000", "10.000", R.drawable.esjeruk, "Perasan jeruk segar dengan es.", "Minuman sederhana yang dibuat dari perasan buah jeruk segar, air, dan es batu. Sangat kaya akan Vitamin C dan menyegarkan di hari yang panas.", "4.6"));
        menuList.add(new MenuItem("Jus Alpukat", "15.000", "18.000", R.drawable.jusalpukat, "Alpukat segar diblender dengan susu.", "Jus kental yang terbuat dari alpukat matang, diblender dengan susu kental manis dan es. Minuman yang mengenyangkan dan penuh nutrisi.", "4.8"));
        menuList.add(new MenuItem("Wedang Ronde", "12.000", "15.000", R.drawable.wedangronde, "Bola ketan dalam kuah jahe hangat.", "Minuman tradisional Jawa berisi bola-bola ketan dengan isian kacang, disajikan dalam kuah jahe panas yang manis dan sedikit pedas.", "4.7"));
        menuList.add(new MenuItem("STMJ", "15.000", "18.000", R.drawable.stmj, "Susu, Telur, Madu, dan Jahe.", "Minuman berkhasiat yang dipercaya dapat meningkatkan stamina. Campuran susu, telur ayam kampung mentah, madu, dan jahe.", "4.6"));
        menuList.add(new MenuItem("Es Cendol", "10.000", "12.000", R.drawable.escendol, "Jeli tepung beras dengan santan dan gula merah.", "Minuman penutup khas Indonesia yang terdiri dari jeli hijau dari tepung beras, disajikan dengan santan dan sirup gula aren cair.", "4.8"));
        menuList.add(new MenuItem("Bir Pletok", "12.000", "15.000", R.drawable.birpletok, "Minuman rempah Betawi non-alkohol.", "Meskipun bernama 'bir', minuman ini sama sekali tidak mengandung alkohol. Terbuat dari campuran rempah-rempah seperti jahe, serai, dan kayu secang.", "4.5"));
        menuList.add(new MenuItem("Susu Jahe", "8.000", "10.000", R.drawable.susujahe, "Susu hangat dengan ekstrak jahe.", "Kombinasi sederhana antara susu segar dan jahe yang dihangatkan. Memberikan rasa nyaman dan membantu meredakan gejala flu.", "4.7"));
        menuList.add(new MenuItem("Teh Tarik", "10.000", "12.000", R.drawable.tehtarik, "Teh susu yang 'ditarik' hingga berbusa.", "Minuman yang populer di Asia Tenggara, dibuat dengan cara menuangkan teh dan susu dari satu wadah ke wadah lain hingga berbusa dan tercampur sempurna.", "4.6"));
        menuList.add(new MenuItem("Es Kelapa Muda", "12.000", "15.000", R.drawable.eskelapa, "Air kelapa segar dengan daging kelapa muda.", "Minuman alami yang sangat menyegarkan, terutama saat cuaca panas. Terdiri dari air kelapa murni dan serutan daging kelapa muda.", "4.9"));
        menuList.add(new MenuItem("Jus Mangga", "15.000", "18.000", R.drawable.jusmangga, "Mangga matang segar yang diblender.", "Jus yang dibuat dari buah mangga harum manis matang, memberikan rasa manis alami dan kesegaran tropis.", "4.8"));
        menuList.add(new MenuItem("Sekoteng", "12.000", "15.000", R.drawable.sekoteng, "Minuman jahe dengan aneka isian.", "Mirip dengan wedang ronde, sekoteng adalah minuman jahe hangat dengan isian seperti pacar cina, potongan roti, dan kacang hijau.", "4.7"));
        menuList.add(new MenuItem("Kopi Joss", "8.000", "10.000", R.drawable.kopijoss, "Kopi hitam dengan arang panas.", "Kopi khas Yogyakarta di mana sebongkah arang panas yang membara dicelupkan ke dalam segelas kopi hitam, menciptakan sensasi dan aroma yang unik.", "4.6"));
        menuList.add(new MenuItem("Es Lidah Buaya", "12.000", "15.000", R.drawable.eslidahbuaya, "Potongan lidah buaya dalam sirup manis.", "Minuman sehat dan menyegarkan yang terbuat dari potongan dadu lidah buaya, disajikan dingin dengan sirup leci atau cocopandan.", "4.5"));
        menuList.add(new MenuItem("Cokelat Panas", "15.000", "18.000", R.drawable.cokelatpanas, "Minuman cokelat kental yang hangat.", "Minuman klasik yang disukai semua kalangan, terbuat dari bubuk kakao berkualitas yang dilarutkan dalam susu panas.", "4.8"));
        menuList.add(new MenuItem("Es Pisang Ijo", "15.000", "18.000", R.drawable.espisangijo, "Pisang berbalut adonan hijau khas Makassar.", "Hidangan penutup khas Makassar yang terdiri dari pisang yang dibalut adonan tepung berwarna hijau, disajikan dengan bubur sumsum, sirup, dan es serut.", "4.7"));
        menuList.add(new MenuItem("Jus Jambu", "12.000", "15.000", R.drawable.jusjambu, "Jambu biji merah yang diblender.", "Jus yang kaya akan vitamin C, terbuat dari jambu biji merah segar yang diblender hingga halus. Memiliki rasa yang khas dan baik untuk kesehatan.", "4.6"));
        menuList.add(new MenuItem("Wedang Uwuh", "10.000", "12.000", R.drawable.wedanguwuh, "Minuman rempah 'sampah' khas Jawa.", "Secara harfiah berarti 'minuman sampah' karena terdiri dari berbagai macam dedaunan rempah seperti cengkeh, pala, dan kayu secang. Sangat berkhasiat.", "4.8"));
        menuList.add(new MenuItem("Bajigur", "10.000", "12.000", R.drawable.bajigur, "Minuman santan dan kopi khas Sunda.", "Minuman hangat yang terbuat dari santan, gula aren, kopi, dan sedikit garam. Rasanya manis, gurih, dan memiliki aroma kopi yang khas.", "4.7"));
        menuList.add(new MenuItem("Es Teler", "18.000", "22.000", R.drawable.esteler, "Campuran buah dalam kuah manis.", "Minuman penutup yang berisi potongan alpukat, nangka, kelapa muda, dan cincau, disajikan dengan santan, susu kental manis, dan es serut.", "4.9"));
        menuList.add(new MenuItem("Jus Sirsak", "15.000", "18.000", R.drawable.jussirsak, "Buah sirsak segar yang diblender.", "Jus dengan cita rasa unik, perpaduan antara manis dan asam yang menyegarkan. Dibuat dari daging buah sirsak matang yang kaya akan serat.", "4.7"));
    }
}
