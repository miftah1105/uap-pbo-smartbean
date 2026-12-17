package com.mycompany.smartbean.model;

public class KopiMentah extends ProdukKopi implements DapatDikirim {
    private int beratKarungKg;

    public KopiMentah(String namaKopi, String asalDaerah, int harga, int beratKarungKg) throws Exception {
        super(namaKopi, asalDaerah, harga);
        if (beratKarungKg <= 0) throw new Exception("Berat karung harus lebih dari 0!");
        this.beratKarungKg = beratKarungKg;
    }
    public int getBeratKarungKg() {
        return this.beratKarungKg;
    }

    public void setBeratKarungKg(int beratKarungKg) {
        if (beratKarungKg > 0) {
            this.beratKarungKg = beratKarungKg;
        } else {
            System.out.println("Berat tidak valid!");
        }
    }

    @Override
    public void tampilkanInfo() {
        System.out.printf("[Kopi Mentah]  Nama: %-15s | Asal: %-10s | Harga: Rp%d/kg | Karung: %d kg%n",
                this.getNamaKopi(), this.getAsalDaerah(), this.getHarga(), this.beratKarungKg);
    }

    @Override
    public void caraPenggunaan() {
        System.out.println("-> Info: Kopi mentah harus disangrai dulu sebelum diseduh.");
    }
    
    @Override
    public void hitungDiskon() {
        System.out.println("-> Diskon: 15% untuk pembelian karung penuh.");
    }

    @Override
    public void prosesKirim() {
        System.out.println("-> [PROSES KIRIM] Karung kopi mentah dikirim via ekspedisi kargo.");
    }
}
