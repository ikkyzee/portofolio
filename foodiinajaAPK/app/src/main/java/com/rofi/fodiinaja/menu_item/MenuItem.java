package com.rofi.fodiinaja.menu_item;

public class MenuItem {
    private String nama;
    private String hargaReguler;
    private String hargaSpecial;
    private int gambarResId;
    private String ringkasan;
    private String deskripsiDetail;
    private String rating; // Field baru untuk rating

    // Constructor diperbarui untuk menerima semua data baru
    public MenuItem(String nama, String hargaReguler, String hargaSpecial, int gambarResId, String ringkasan, String deskripsiDetail, String rating) {
        this.nama = nama;
        this.hargaReguler = hargaReguler;
        this.hargaSpecial = hargaSpecial;
        this.gambarResId = gambarResId;
        this.ringkasan = ringkasan;
        this.deskripsiDetail = deskripsiDetail;
        this.rating = rating;
    }

    // Getter
    public String getNama() { return nama; }
    public String getHargaReguler() { return hargaReguler; }
    public String getHargaSpecial() { return hargaSpecial; }
    public int getGambarResId() { return gambarResId; }
    public String getRingkasan() { return ringkasan; }
    public String getDeskripsiDetail() { return deskripsiDetail; }
    public String getRating() { return rating; } // Getter untuk rating
}
