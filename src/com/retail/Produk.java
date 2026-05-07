package com.retail;

public class Produk {
    String nama;
    int harga;
    int stok;

    public Produk(String nama, int harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public void tampilkan() {
        System.out.println("Nama: " + nama +
                ", Harga: " + harga +
                ", Stok: " + stok);
    }
}