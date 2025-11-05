package com.example.rekomendasimakanan.model;

public class Makanan {
    private String nama;
    private int harga;
    private String deskripsi;

    public Makanan(String nama, int harga, String deskripsi) {
        this.nama = nama;
        this.harga = harga;
        this.deskripsi = deskripsi;
    }

    public String getNama() { return nama; }
    public int getHarga() { return harga; }
    public String getDeskripsi() { return deskripsi; }
}
