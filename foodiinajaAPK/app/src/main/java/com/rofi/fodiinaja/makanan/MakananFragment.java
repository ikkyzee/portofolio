package com.rofi.fodiinaja.makanan;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.rofi.fodiinaja.menu_adapter.MenuAdapter;
import com.rofi.fodiinaja.menu_item.MenuItem;
import com.rofi.fodiinaja.R;

import java.util.ArrayList;
import java.util.List;

public class MakananFragment extends Fragment {

    private RecyclerView rvMakanan;
    private MenuAdapter menuAdapter;
    private List<MenuItem> menuList;
    private EditText etSearch;
    private TextView tvDataNotFound;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_makanan, container, false);

        rvMakanan = view.findViewById(R.id.rv_makanan_list);
        etSearch = view.findViewById(R.id.et_search_menu);

        setupRecyclerView();

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {filter(s.toString());
            }
        });

        return view;
    }

    private void filter(String text) {
        ArrayList<MenuItem> filteredList = new ArrayList<>();
        for (MenuItem item : menuList) {
            if (item.getNama().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        menuAdapter.filterList(filteredList);
    }

    private void setupRecyclerView() {
        menuList = new ArrayList<>();
        prepareDataMakanan();

        menuAdapter = new MenuAdapter(menuList);
        rvMakanan.setLayoutManager(new LinearLayoutManager(getContext()));
        rvMakanan.setAdapter(menuAdapter);
    }

    private void prepareDataMakanan() {
        menuList.add(new MenuItem("Mie Ayam", "15.000", "20.000", R.drawable.mieayam, "Mie kenyal dengan topping ayam kecap gurih.", "Mie Ayam adalah hidangan khas Indonesia yang terbuat dari mie gandum yang dibumbui dengan topping ayam potong dadu. Hidangan ini sangat populer dan dapat ditemukan di seluruh negeri. Paling nikmat disantap saat makan siang.", "4.8"));
        menuList.add(new MenuItem("Bakso Sapi", "18.000", "23.000", R.drawable.baksosapi, "Bola daging sapi asli dalam kuah kaldu hangat.", "Bakso adalah bola daging yang umumnya terbuat dari daging sapi giling, disajikan dalam kuah kaldu bening dengan mie, bihun, dan sayuran, bakso menjadi makanan penghangat yang sempurna.", "4.7"));
        menuList.add(new MenuItem("Nasi Goreng", "17.000", "22.000", R.drawable.nasigoreng, "Nasi goreng klasik dengan telur mata sapi.", "Dianggap sebagai salah satu hidangan nasional Indonesia, Nasi Goreng adalah nasi yang digoreng dengan bumbu khas seperti bawang, cabai, dan kecap manis. Cocok dinikmati kapan saja.", "4.9"));
        menuList.add(new MenuItem("Sate Ayam", "20.000", "25.000", R.drawable.sateayam, "Daging ayam bakar dengan saus kacang nikmat.", "Sate adalah hidangan daging yang ditusuk dan dibakar di atas arang. Sate Ayam disajikan dengan saus kacang yang kaya rasa, lontong, dan irisan bawang merah. Hidangan ini sangat cocok untuk acara kumpul-kumpul.", "4.8"));
        menuList.add(new MenuItem("Rendang", "25.000", "30.000", R.drawable.rendang, "Daging sapi kaya rempah khas Minang.", "Rendang adalah Berasal dari Minangkabau, Rendang adalah hidangan daging sapi yang dimasak perlahan dalam santan dan rempah-rempah hingga bumbunya meresap sempurna. Kelezatannya yang mendunia membuatnya cocok disantap pada acara-acara istimewa.", "5.0"));
        menuList.add(new MenuItem("Gado-gado", "15.000", "18.000", R.drawable.gadogado, "Salad sayuran segar dengan saus kacang.", "Gado-gado adalah salad versi Indonesia, terdiri dari sayuran rebus, lontong, tahu, dan telur yang disiram dengan saus kacang. Hidangan sehat ini sangat pas untuk makan siang yang ringan namun mengenyangkan.", "4..6"));
        menuList.add(new MenuItem("Soto Ayam", "16.000", "20.000", R.drawable.sotoayam, "Sup ayam kuning bening yang menyegarkan.", "Soto Ayam adalah sup ayam tradisional dengan kuah kuning dari kunyit. Disajikan dengan soun, tauge, dan telur rebus, hidangan ini paling nikmat disantap hangat-hangat untuk sarapan atau saat tidak enak badan.", "4.7"));
        menuList.add(new MenuItem("Rawon", "22.000", "27.000", R.drawable.rawon, "Sup daging berkuah hitam dari kluwek.", "Rawon adalah hidangan khas Jawa Timur berupa sup daging sapi dengan kuah hitam pekat yang khas dari bumbu kluwek. Rasanya yang unik dan kaya rempah membuatnya menjadi pilihan makan siang atau malam yang memuaskan.", "4.8"));
        menuList.add(new MenuItem("Gudeg", "20.000", "25.000", R.drawable.gudeg, "Nangka muda manis khas Yogyakarta.", "Gudeg adalah hidangan ikonik dari Yogyakarta, terbuat dari nangka muda yang dimasak lama dengan santan dan gula aren. Rasanya yang manis dan legit cocok disantap dengan nasi hangat, krecek, dan opor ayam.", "4.7"));
        menuList.add(new MenuItem("Pempek", "18.000", "22.000", R.drawable.pempek, "Kue ikan goreng dengan kuah cuka.", "Berasal dari Palembang, Pempek terbuat dari adonan ikan dan sagu yang digoreng. Disajikan dengan kuah cuka (cuko) yang asam, manis, dan pedas, pempek adalah camilan yang lezat dinikmati kapan saja.", "4.6"));
        menuList.add(new MenuItem("Ikan Bakar", "30.000", "35.000", R.drawable.ikanbakar, "Ikan segar dibakar dengan bumbu khas.", "Ikan Bakar adalah hidangan populer di daerah pesisir Indonesia. Ikan segar dibumbui lalu dibakar di atas arang, menghasilkan aroma smokey yang khas. Sangat cocok untuk makan malam bersama keluarga.", "4.8"));
        menuList.add(new MenuItem("Ayam Goreng", "18.000", "22.000", R.drawable.ayamgoreng, "Ayam goreng renyah bumbu kuning.", "Ayam Goreng gaya Indonesia diungkep terlebih dahulu dengan bumbu rempah seperti kunyit dan lengkuas sebelum digoreng. Hasilnya adalah ayam yang sangat beraroma, renyah di luar, dan empuk di dalam.", "4.7"));
        menuList.add(new MenuItem("Nasi Uduk", "12.000", "15.000", R.drawable.nasiuduk, "Nasi gurih dimasak dengan santan.", "Nasi Uduk adalah hidangan khas Betawi berupa nasi yang dimasak dengan santan, serai, dan daun salam. Biasanya disajikan dengan berbagai lauk seperti ayam goreng, telur balado, dan semur jengkol untuk sarapan.", "4.6"));
        menuList.add(new MenuItem("Ketoprak", "14.000", "17.000", R.drawable.ketoprak, "Lontong dan tahu dengan saus kacang.", "Ketoprak adalah makanan khas Jakarta yang terdiri dari lontong, tahu, bihun, dan tauge yang disiram saus kacang bawang putih. Hidangan vegetarian ini sangat populer sebagai menu makan malam.", "4.5"));
        menuList.add(new MenuItem("Siomay", "15.000", "20.000", R.drawable.siomay, "Kukusan ikan tenggiri dan sayuran.", "Siomay Bandung adalah hidangan kukus yang terbuat dari ikan tenggiri, disajikan bersama kentang, kol, pare, dan telur. Semuanya disiram dengan saus kacang kental dan perasan jeruk limau.", "4.7"));
        menuList.add(new MenuItem("Batagor", "15.000", "20.000", R.drawable.batagor, "Bakso tahu goreng khas Bandung.", "Singkatan dari Bakso Tahu Goreng, Batagor adalah camilan khas Bandung yang terbuat dari adonan ikan dan tahu yang digoreng renyah. Sama seperti siomay, batagor dinikmati dengan saus kacang.", "4.6"));
        menuList.add(new MenuItem("Martabak Telur", "25.000", "30.000", R.drawable.martabaktelur, "Adonan renyah isi telur dan daging.", "Martabak Telur adalah hidangan gurih yang populer sebagai camilan malam. Terbuat dari adonan tepung tipis yang diisi dengan campuran telur, daging cincang, dan daun bawang, lalu disajikan dengan kuah cuka.", "4.8"));
        menuList.add(new MenuItem("Martabak Manis", "30.000", "40.000", R.drawable.martabakmanis, "Kue tebal dengan aneka topping manis.", "Juga dikenal sebagai Terang Bulan, Martabak Manis adalah kue tebal dan lembut yang dimasak di atas wajan datar. Topping klasiknya meliputi cokelat, keju, kacang, dan susu kental manis. Cocok untuk hidangan penutup.", "4.7"));
        menuList.add(new MenuItem("Ayam Bakar", "20.000", "25.000", R.drawable.ayambakar, "Ayam bakar bumbu kecap manis.", "Berbeda dengan sate, Ayam Bakar biasanya disajikan dalam potongan lebih besar. Ayam diungkep lalu dibakar sambil diolesi bumbu kecap manis, menghasilkan rasa manis-gurih dengan aroma bakaran yang khas.", "4.8"));
        menuList.add(new MenuItem("Sop Buntut", "40.000", "50.000", R.drawable.sopbuntut, "Sup buntut sapi yang kaya rempah.", "Sop Buntut adalah sup mewah yang terbuat dari potongan buntut sapi. Dimasak hingga sangat empuk dalam kuah kaldu bening yang kaya akan rempah seperti pala dan cengkeh. Paling nikmat disantap saat cuaca sejuk.", "4.9"));
        menuList.add(new MenuItem("Pepes Ikan", "22.000", "26.000", R.drawable.pepesikan, "Ikan kukus dalam bungkus daun pisang.", "Pepes adalah metode memasak khas Sunda. Ikan dibumbui dengan bumbu halus, tomat, dan kemangi, lalu dibungkus rapat dengan daun pisang dan dikukus atau dibakar. Aroma daun pisang yang terbakar menambah kelezatan hidangan ini.", "4.7"));
        menuList.add(new MenuItem("Tongseng", "28.000", "33.000", R.drawable.tongseng, "Gulai daging pedas manis dengan sayuran.", "Tongseng adalah hidangan mirip gulai namun dengan bumbu yang lebih tajam dan manis. Biasanya menggunakan daging kambing atau sapi, dimasak dengan tambahan sayuran seperti kol dan tomat, memberikan tekstur renyah.", "4.8"));
        menuList.add(new MenuItem("Opor Ayam", "23.000", "28.000", R.drawable.oporayam, "Ayam kuah santan kuning yang gurih.", "Opor Ayam adalah hidangan wajib saat perayaan Idul Fitri. Ayam dimasak dalam kuah santan berwarna kuning pucat yang gurih dan tidak terlalu pedas. Sangat cocok disantap dengan ketupat.", "4.7"));
        menuList.add(new MenuItem("Kerak Telor", "15.000", "20.000", R.drawable.keraktelor, "Omelet ketan khas Betawi.", "Kerak Telor adalah jajanan ikonik Jakarta. Terbuat dari beras ketan, telur, dan ebi yang dimasak di atas wajan kecil dengan arang. Disajikan dengan taburan serundeng kelapa dan bawang goreng.", "4.6"));
    }
}
