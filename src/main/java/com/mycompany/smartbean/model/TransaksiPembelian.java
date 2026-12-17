package com.mycompany.smartbean.model;

import java.io.FileWriter;
import java.io.IOException;

public class TransaksiPembelian {

    public static void prosesBeli(Pelanggan pelanggan, ProdukKopi kopi) {
        System.out.println("\n===== STRUK TRANSAKSI =====");
        System.out.println("Pembeli : " + pelanggan.getNama() + " (" + pelanggan.getKode() + ")");
        System.out.println("Produk  : " + kopi.getNamaKopi());
        System.out.println("Harga   : Rp" + kopi.getHarga() + "/kg");
        System.out.println("Status  : Berhasil dicatat di sistem.");

        kopi.caraPenggunaan();

        if (kopi instanceof DapatDikirim) {
            ((DapatDikirim) kopi).prosesKirim();
        }
        System.out.println("===========================");

        try (FileWriter pipaTulis = new FileWriter("log_transaksi.txt", true)) {
            pipaTulis.write("Pembeli: " + pelanggan.getNama() + " | Produk: " + kopi.getNamaKopi() + "\n");
        } catch (IOException e) {
            System.out.println("Gagal menulis log: " + e.getMessage());
        }
    }
}
