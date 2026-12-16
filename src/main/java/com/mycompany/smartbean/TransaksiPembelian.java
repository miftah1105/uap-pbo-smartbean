package com.mycompany.smartbean;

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
    }
}
