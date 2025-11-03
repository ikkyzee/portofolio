package com.rofi.fodiinaja.rekomendasi_item;

// Class ini berfungsi sebagai "model" atau "cetakan" data untuk setiap item
// yang akan ditampilkan dalam daftar rekomendasi di halaman Beranda.
public class RekomendasiItem {

    // Variabel (fields) untuk menyimpan informasi setiap item.
    private String nama; // Untuk menyimpan nama makanan/minuman.
    private int gambar; // Untuk menyimpan ID resource gambar dari folder drawable.
    private String deskripsi; // Untuk menyimpan teks deskripsi singkat.

    // Constructor adalah metode yang dipanggil saat objek RekomendasiItem baru dibuat.
    // Ini digunakan untuk menginisialisasi semua variabel di atas dengan nilai yang diberikan.
    public RekomendasiItem(String nama, int gambar, String deskripsi) {
        this.nama = nama;
        this.gambar = gambar;
        this.deskripsi = deskripsi;
    }

    // Getter adalah metode untuk mengambil (get) nilai dari variabel privat.

    // Mengembalikan nama item.
    public String getNama() {
        return nama;
    }

    // Mengembalikan ID gambar item.
    public int getGambar() {
        return gambar;
    }

    // Mengembalikan deskripsi item.
    public String getDeskripsi() {
        return deskripsi;
    }
}
