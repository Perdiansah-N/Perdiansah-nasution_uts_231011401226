package com.retail;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Produk> daftarProduk = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Tambah Produk");
            System.out.println("2. Simulasi Pembelian");
            System.out.println("3. Tampilkan Semua Produk");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1 -> tambahProduk();
                case 2 -> simulasiPembelian();
                case 3 -> tampilkanSemuaProduk();
                case 0 -> System.out.println("Program selesai");
                default -> System.out.println("Pilihan tidak valid");
            }

        } while (pilihan != 0);
    }

    static void tambahProduk() {

        System.out.print("Nama Produk : ");
        String nama = input.nextLine();

        System.out.print("Harga Produk : ");
        int harga = input.nextInt();

        System.out.print("Stok Produk : ");
        int stok = input.nextInt();
        input.nextLine();

        daftarProduk.add(new Produk(nama, harga, stok));

        System.out.println("Produk berhasil ditambahkan");
    }

    static void simulasiPembelian() {

        if (daftarProduk.isEmpty()) {
            System.out.println("Produk masih kosong");
            return;
        }

        tampilkanSemuaProduk();

        System.out.print("Pilih Produk : ");
        int index = input.nextInt() - 1;

        if (index >= 0 && index < daftarProduk.size()) {

            Produk p = daftarProduk.get(index);

            System.out.print("Jumlah Pembelian : ");
            int jumlah = input.nextInt();
            input.nextLine();

            if (jumlah <= p.stok) {

                int total = jumlah * p.harga;
                p.stok -= jumlah;

                System.out.println("Total Bayar : " + total);
                System.out.println("Simulasi pembelian berhasil");

            } else {
                System.out.println("Stok tidak cukup");
            }

        } else {
            System.out.println("Produk tidak ditemukan");
        }
    }

    static void tampilkanSemuaProduk() {

        if (daftarProduk.isEmpty()) {
            System.out.println("Belum ada produk");
            return;
        }

        System.out.println("\n=== DAFTAR PRODUK ===");

        for (int i = 0; i < daftarProduk.size(); i++) {

            System.out.print((i + 1) + ". ");
            daftarProduk.get(i).tampilkan();
        }
    }
}