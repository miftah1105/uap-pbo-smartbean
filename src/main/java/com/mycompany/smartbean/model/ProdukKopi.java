package com.mycompany.smartbean.model;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class ProdukKopi implements Serializable {

    private static final long serialVersionUID = 1L;

    private String namaKopi;
    private String asalDaerah;
    private int harga;

    private LocalDate tanggalMasuk;
    private String catatan;

    public static int totalKopiBerhasilDibuat = 0;

    public ProdukKopi(String namaKopi, String asalDaerah, int harga) throws Exception {
        if (harga <= 0) {
            throw new Exception("Harga tidak valid (harus lebih dari nol)!");
        }
        this.namaKopi = namaKopi;
        this.asalDaerah = asalDaerah;
        this.harga = harga;
        totalKopiBerhasilDibuat++;
    }

    public LocalDate getTanggalMasuk() {
        return this.tanggalMasuk;
    }

    public void setTanggalMasuk(LocalDate tanggalMasuk) {
        this.tanggalMasuk = tanggalMasuk;
    }

    public String getCatatan() {
        return this.catatan;
    }

    public void setCatatan(String catatan) {
        this.catatan = catatan;
    }

    public String getNamaKopi() {
        return this.namaKopi;
    }

    public void setNamaKopi(String namaKopi) {
        this.namaKopi = namaKopi;
    }

    public String getAsalDaerah() {
        return this.asalDaerah;
    }

    public void setAsalDaerah(String asalDaerah) {
        this.asalDaerah = asalDaerah;
    }

    public int getHarga() {
        return this.harga;
    }

    public void setHarga(int harga) {
        if (harga > 0) {
            this.harga = harga;
        } else {
            System.out.println("Harga tidak valid!");
        }
    }

    public void tampilkanInfo() {
        System.out.printf("Nama: %-15s | Asal: %-12s | Harga: Rp%d/kg%n",
                this.namaKopi, this.asalDaerah, this.harga);
    }

    public void caraPenggunaan() {
        System.out.println("-> Info: Produk kopi disimpan di tempat kering dan tertutup.");
    }

    public abstract void hitungDiskon();
}
