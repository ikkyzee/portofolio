package com.rofi.fodiinaja.model;

public class RekomendasiItem {

    private String nama;
    private int gambar; // Menggunakan int untuk menyimpan ID resource drawable

    public RekomendasiItem(String nama, int gambar) {
        this.nama = nama;
        this.gambar = gambar;
    }

    public String getNama() {
        return nama;
    }

    public int getGambar() {
        return gambar;
    }
}
