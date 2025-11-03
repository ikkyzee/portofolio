package com.rofi.fodiinaja.informasi;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.rofi.fodiinaja.menu_item.MenuItem;
import com.rofi.fodiinaja.R;
import com.rofi.fodiinaja.harga_adapter.HargaAdapter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class InformasiFragment extends Fragment {

    private Spinner spinnerKategori;
    private RecyclerView recyclerMenu;
    private HargaAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_informasi, container, false);

        spinnerKategori = view.findViewById(R.id.spinnerKategori);
        recyclerMenu = view.findViewById(R.id.recyclerMenu);
        recyclerMenu.setLayoutManager(new LinearLayoutManager(requireContext()));

        ArrayAdapter<CharSequence> adapterSpinner = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.kategori_array,
                R.layout.spinner_item_poppins
        );
        adapterSpinner.setDropDownViewResource(R.layout.spinner_item_poppins);
        spinnerKategori.setAdapter(adapterSpinner);


        spinnerKategori.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String kategori = parent.getItemAtPosition(position).toString();
                tampilkanInformasi(kategori);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        if (spinnerKategori.getAdapter().getCount() > 0) {
            tampilkanInformasi(spinnerKategori.getItemAtPosition(0).toString());
        }

        return view;
    }

    private void tampilkanInformasi(String kategori) {
        List<MenuItem> data = new ArrayList<>();

        if (kategori.equals("Makanan")) {
            data = Arrays.asList(
                    new MenuItem("Mie Ayam", "15.000", "20.000", R.drawable.mieayam, "Mie kenyal dengan topping ayam kecap gurih.", "Mie Ayam adalah hidangan khas Indonesia yang terbuat dari mie gandum yang dibumbui dengan topping ayam potong dadu. Hidangan ini sangat populer dan dapat ditemukan di seluruh negeri. Paling nikmat disantap saat makan siang.", "4.8"),
                    new MenuItem("Bakso Sapi", "18.000", "23.000", R.drawable.baksosapi, "Bola daging sapi asli dalam kuah kaldu hangat.", "Bakso adalah bola daging yang umumnya terbuat dari daging sapi giling, disajikan dalam kuah kaldu bening dengan mie, bihun, dan sayuran, bakso menjadi makanan penghangat yang sempurna.", "4.7"),
                    new MenuItem("Nasi Goreng", "17.000", "22.000", R.drawable.nasigoreng, "Nasi goreng klasik dengan telur mata sapi.", "Dianggap sebagai salah satu hidangan nasional Indonesia, Nasi Goreng adalah nasi yang digoreng dengan bumbu khas seperti bawang, cabai, dan kecap manis. Cocok dinikmati kapan saja.", "4.9"),
                    new MenuItem("Sate Ayam", "20.000", "25.000", R.drawable.sateayam, "Daging ayam bakar dengan saus kacang nikmat.", "Sate adalah hidangan daging yang ditusuk dan dibakar di atas arang. Sate Ayam disajikan dengan saus kacang yang kaya rasa, lontong, dan irisan bawang merah. Hidangan ini sangat cocok untuk acara kumpul-kumpul.", "4.8"),
                    new MenuItem("Rendang", "25.000", "30.000", R.drawable.rendang, "Daging sapi kaya rempah khas Minang.", "Berasal dari Minangkabau, Rendang adalah hidangan daging sapi yang dimasak perlahan dalam santan dan rempah-rempah hingga bumbunya meresap sempurna. Kelezatannya yang mendunia membuatnya cocok disantap pada acara-acara istimewa.", "5.0"),
                    new MenuItem("Gado-gado", "15.000", "18.000", R.drawable.gadogado, "Salad sayuran segar dengan saus kacang.", "Gado-gado adalah salad versi Indonesia, terdiri dari sayuran rebus, lontong, tahu, dan telur yang disiram dengan saus kacang. Hidangan sehat ini sangat pas untuk makan siang yang ringan namun mengenyangkan.", "4.6"),
                    new MenuItem("Soto Ayam", "16.000", "20.000", R.drawable.sotoayam, "Sup ayam kuning bening yang menyegarkan.", "Soto Ayam adalah sup ayam tradisional dengan kuah kuning dari kunyit. Disajikan dengan soun, tauge, dan telur rebus, hidangan ini paling nikmat disantap hangat-hangat untuk sarapan atau saat tidak enak badan.", "4.7"),
                    new MenuItem("Rawon", "22.000", "27.000", R.drawable.rawon, "Sup daging berkuah hitam dari kluwek.", "Rawon adalah hidangan khas Jawa Timur berupa sup daging sapi dengan kuah hitam pekat yang khas dari bumbu kluwek. Rasanya yang unik dan kaya rempah membuatnya menjadi pilihan makan siang atau malam yang memuaskan.", "4.8"),
                    new MenuItem("Gudeg", "20.000", "25.000", R.drawable.gudeg, "Nangka muda manis khas Yogyakarta.", "Gudeg adalah hidangan ikonik dari Yogyakarta, terbuat dari nangka muda yang dimasak lama dengan santan dan gula aren. Rasanya yang manis dan legit cocok disantap dengan nasi hangat, krecek, dan opor ayam.", "4.7"),
                    new MenuItem("Pempek", "18.000", "22.000", R.drawable.pempek, "Kue ikan goreng dengan kuah cuka.", "Berasal dari Palembang, Pempek terbuat dari adonan ikan dan sagu yang digoreng. Disajikan dengan kuah cuka (cuko) yang asam, manis, dan pedas, pempek adalah camilan yang lezat dinikmati kapan saja.", "4.6"),
                    new MenuItem("Ikan Bakar", "30.000", "35.000", R.drawable.ikanbakar, "Ikan segar dibakar dengan bumbu khas.", "Ikan Bakar adalah hidangan populer di daerah pesisir Indonesia. Ikan segar dibumbui lalu dibakar di atas arang, menghasilkan aroma smokey yang khas. Sangat cocok untuk makan malam bersama keluarga.", "4.8"),
                    new MenuItem("Ayam Goreng", "18.000", "22.000", R.drawable.ayamgoreng, "Ayam goreng renyah bumbu kuning.", "Ayam Goreng gaya Indonesia diungkep terlebih dahulu dengan bumbu rempah seperti kunyit dan lengkuas sebelum digoreng. Hasilnya adalah ayam yang sangat beraroma, renyah di luar, dan empuk di dalam.", "4.7"),
                    new MenuItem("Nasi Uduk", "12.000", "15.000", R.drawable.nasiuduk, "Nasi gurih dimasak dengan santan.", "Nasi Uduk adalah hidangan khas Betawi berupa nasi yang dimasak dengan santan, serai, dan daun salam. Biasanya disajikan dengan berbagai lauk seperti ayam goreng, telur balado, dan semur jengkol untuk sarapan.", "4.6"),
                    new MenuItem("Ketoprak", "14.000", "17.000", R.drawable.ketoprak, "Lontong dan tahu dengan saus kacang.", "Ketoprak adalah makanan khas Jakarta yang terdiri dari lontong, tahu, bihun, dan tauge yang disiram saus kacang bawang putih. Hidangan vegetarian ini sangat populer sebagai menu makan malam.", "4.5"),
                    new MenuItem("Siomay", "15.000", "20.000", R.drawable.siomay, "Kukusan ikan tenggiri dan sayuran.", "Siomay Bandung adalah hidangan kukus yang terbuat dari ikan tenggiri, disajikan bersama kentang, kol, pare, dan telur. Semuanya disiram dengan saus kacang kental dan perasan jeruk limau.", "4.7"),
                    new MenuItem("Batagor", "15.000", "20.000", R.drawable.batagor, "Bakso tahu goreng khas Bandung.", "Singkatan dari Bakso Tahu Goreng, Batagor adalah camilan khas Bandung yang terbuat dari adonan ikan dan tahu yang digoreng renyah. Sama seperti siomay, batagor dinikmati dengan saus kacang.", "4.6"),
                    new MenuItem("Martabak Telur", "25.000", "30.000", R.drawable.martabaktelur, "Adonan renyah isi telur dan daging.", "Martabak Telur adalah hidangan gurih yang populer sebagai camilan malam. Terbuat dari adonan tepung tipis yang diisi dengan campuran telur, daging cincang, dan daun bawang, lalu disajikan dengan kuah cuka.", "4.8"),
                    new MenuItem("Martabak Manis", "30.000", "40.000", R.drawable.martabakmanis, "Kue tebal dengan aneka topping manis.", "Juga dikenal sebagai Terang Bulan, Martabak Manis adalah kue tebal dan lembut yang dimasak di atas wajan datar. Topping klasiknya meliputi cokelat, keju, kacang, dan susu kental manis. Cocok untuk hidangan penutup.", "4.7"),
                    new MenuItem("Ayam Bakar", "20.000", "25.000", R.drawable.ayambakar, "Ayam bakar bumbu kecap manis.", "Berbeda dengan sate, Ayam Bakar biasanya disajikan dalam potongan lebih besar. Ayam diungkep lalu dibakar sambil diolesi bumbu kecap manis, menghasilkan rasa manis-gurih dengan aroma bakaran yang khas.", "4.8"),
                    new MenuItem("Sop Buntut", "40.000", "50.000", R.drawable.sopbuntut, "Sup buntut sapi yang kaya rempah.", "Sop Buntut adalah sup mewah yang terbuat dari potongan buntut sapi. Dimasak hingga sangat empuk dalam kuah kaldu bening yang kaya akan rempah seperti pala dan cengkeh. Paling nikmat disantap saat cuaca sejuk.", "4.9"),
                    new MenuItem("Pepes Ikan", "22.000", "26.000", R.drawable.pepesikan, "Ikan kukus dalam bungkus daun pisang.", "Pepes adalah metode memasak khas Sunda. Ikan dibumbui dengan bumbu halus, tomat, dan kemangi, lalu dibungkus rapat dengan daun pisang dan dikukus atau dibakar. Aroma daun pisang yang terbakar menambah kelezatan hidangan ini.", "4.7"),
                    new MenuItem("Tongseng", "28.000", "33.000", R.drawable.tongseng, "Gulai daging pedas manis dengan sayuran.", "Tongseng adalah hidangan mirip gulai namun dengan bumbu yang lebih tajam dan manis. Biasanya menggunakan daging kambing atau sapi, dimasak dengan tambahan sayuran seperti kol dan tomat, memberikan tekstur renyah.", "4.8"),
                    new MenuItem("Opor Ayam", "23.000", "28.000", R.drawable.oporayam, "Ayam kuah santan kuning yang gurih.", "Opor Ayam adalah hidangan wajib saat perayaan Idul Fitri. Ayam dimasak dalam kuah santan berwarna kuning pucat yang gurih dan tidak terlalu pedas. Sangat cocok disantap dengan ketupat.", "4.7"),
                    new MenuItem("Kerak Telor", "15.000", "20.000", R.drawable.keraktelor, "Omelet ketan khas Betawi.", "Kerak Telor adalah jajanan ikonik Jakarta. Terbuat dari beras ketan, telur, dan ebi yang dimasak di atas wajan kecil dengan arang. Disajikan dengan taburan serundeng kelapa dan bawang goreng.", "4.6")
            );
        } else if (kategori.equals("Minuman")) {
            data = Arrays.asList(
                    new MenuItem("Es Teh Manis", "5.000", "7.000", R.drawable.estehmanis, "Teh manis dingin yang menyegarkan.", "Minuman klasik yang cocok untuk segala suasana, terbuat dari seduhan teh berkualitas dengan tambahan gula.", "4.5"),
                    new MenuItem("Bandrek", "10.000", "12.000", R.drawable.bandrek, "Minuman jahe hangat khas Sunda.", "Minuman tradisional Sunda yang terbuat dari jahe, gula aren, dan rempah-rempah lainnya, cocok untuk menghangatkan tubuh.", "4.8"),
                    new MenuItem("Kopi Panas", "6.000", "8.000", R.drawable.kopipanas, "Kopi hitam panas untuk memulai hari.", "Kopi hitam klasik yang diseduh dari biji kopi pilihan, memberikan semangat dan energi untuk aktivitas Anda.", "4.7"),
                    new MenuItem("Air Putih", "3.000", "3.000", R.drawable.airputih, "Air mineral murni yang menyehatkan.", "Pilihan paling sehat untuk menghilangkan dahaga dan menjaga hidrasi tubuh sepanjang hari.", "5.0"),
                    new MenuItem("Es Jeruk", "8.000", "10.000", R.drawable.esjeruk, "Perasan jeruk segar dengan es.", "Minuman sederhana yang dibuat dari perasan buah jeruk segar, air, dan es batu. Sangat kaya akan Vitamin C dan menyegarkan di hari yang panas.", "4.6"),
                    new MenuItem("Jus Alpukat", "15.000", "18.000", R.drawable.jusalpukat, "Alpukat segar diblender dengan susu.", "Jus kental yang terbuat dari alpukat matang, diblender dengan susu kental manis dan es. Minuman yang mengenyangkan dan penuh nutrisi.", "4.8"),
                    new MenuItem("Wedang Ronde", "12.000", "15.000", R.drawable.wedangronde, "Bola ketan dalam kuah jahe hangat.", "Minuman tradisional Jawa berisi bola-bola ketan dengan isian kacang, disajikan dalam kuah jahe panas yang manis dan sedikit pedas.", "4.7"),
                    new MenuItem("STMJ", "15.000", "18.000", R.drawable.stmj, "Susu, Telur, Madu, dan Jahe.", "Minuman berkhasiat yang dipercaya dapat meningkatkan stamina. Campuran susu, telur ayam kampung mentah, madu, dan jahe.", "4.6"),
                    new MenuItem("Es Cendol", "10.000", "12.000", R.drawable.escendol, "Jeli tepung beras dengan santan dan gula merah.", "Minuman penutup khas Indonesia yang terdiri dari jeli hijau dari tepung beras, disajikan dengan santan dan sirup gula aren cair.", "4.8"),
                    new MenuItem("Bir Pletok", "12.000", "15.000", R.drawable.birpletok, "Minuman rempah Betawi non-alkohol.", "Meskipun bernama 'bir', minuman ini sama sekali tidak mengandung alkohol. Terbuat dari campuran rempah-rempah seperti jahe, serai, dan kayu secang.", "4.5"),
                    new MenuItem("Susu Jahe", "8.000", "10.000", R.drawable.susujahe, "Susu hangat dengan ekstrak jahe.", "Kombinasi sederhana antara susu segar dan jahe yang dihangatkan. Memberikan rasa nyaman dan membantu meredakan gejala flu.", "4.7"),
                    new MenuItem("Teh Tarik", "10.000", "12.000", R.drawable.tehtarik, "Teh susu yang 'ditarik' hingga berbusa.", "Minuman yang populer di Asia Tenggara, dibuat dengan cara menuangkan teh dan susu dari satu wadah ke wadah lain hingga berbusa dan tercampur sempurna.", "4.6"),
                    new MenuItem("Es Kelapa Muda", "12.000", "15.000", R.drawable.eskelapa, "Air kelapa segar dengan daging kelapa muda.", "Minuman alami yang sangat menyegarkan, terutama saat cuaca panas. Terdiri dari air kelapa murni dan serutan daging kelapa muda.", "4.9"),
                    new MenuItem("Jus Mangga", "15.000", "18.000", R.drawable.jusmangga, "Mangga matang segar yang diblender.", "Jus yang dibuat dari buah mangga harum manis matang, memberikan rasa manis alami dan kesegaran tropis.", "4.8"),
                    new MenuItem("Sekoteng", "12.000", "15.000", R.drawable.sekoteng, "Minuman jahe dengan aneka isian.", "Mirip dengan wedang ronde, sekoteng adalah minuman jahe hangat dengan isian seperti pacar cina, potongan roti, dan kacang hijau.", "4.7"),
                    new MenuItem("Kopi Joss", "8.000", "10.000", R.drawable.kopijoss, "Kopi hitam dengan arang panas.", "Kopi khas Yogyakarta di mana sebongkah arang panas yang membara dicelupkan ke dalam segelas kopi hitam, menciptakan sensasi dan aroma yang unik.", "4.6"),
                    new MenuItem("Es Lidah Buaya", "12.000", "15.000", R.drawable.eslidahbuaya, "Potongan lidah buaya dalam sirup manis.", "Minuman sehat dan menyegarkan yang terbuat dari potongan dadu lidah buaya, disajikan dingin dengan sirup leci atau cocopandan.", "4.5"),
                    new MenuItem("Cokelat Panas", "15.000", "18.000", R.drawable.cokelatpanas, "Minuman cokelat kental yang hangat.", "Minuman klasik yang disukai semua kalangan, terbuat dari bubuk kakao berkualitas yang dilarutkan dalam susu panas.", "4.8"),
                    new MenuItem("Es Pisang Ijo", "15.000", "18.000", R.drawable.espisangijo, "Pisang berbalut adonan hijau khas Makassar.", "Hidangan penutup khas Makassar yang terdiri dari pisang yang dibalut adonan tepung berwarna hijau, disajikan dengan bubur sumsum, sirup, dan es serut.", "4.7"),
                    new MenuItem("Jus Jambu", "12.000", "15.000", R.drawable.jusjambu, "Jambu biji merah yang diblender.", "Jus yang kaya akan vitamin C, terbuat dari jambu biji merah segar yang diblender hingga halus. Memiliki rasa yang khas dan baik untuk kesehatan.", "4.6")
            );
        }

        adapter = new HargaAdapter(data);
        recyclerMenu.setAdapter(adapter);
    }
}
