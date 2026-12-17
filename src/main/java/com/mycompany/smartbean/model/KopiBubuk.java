package com.mycompany.smartbean.model;

public class KopiBubuk extends ProdukKopi implements DapatDinilai {
    private String ukuranGiling;

    public KopiBubuk(String namaKopi, String asalDaerah, int harga, String ukuranGiling) throws Exception {
        super(namaKopi, asalDaerah, harga);
        if (ukuranGiling.isBlank()) throw new Exception("Ukuran giling tidak boleh kosong!");
        this.ukuranGiling = ukuranGiling;
    }

    public String getUkuranGiling() {
        return this.ukuranGiling;
    }

    public void setUkuranGiling(String ukuranGiling) {
        if (ukuranGiling.equalsIgnoreCase("Halus") || ukuranGiling.equalsIgnoreCase("Sedang")
                || ukuranGiling.equalsIgnoreCase("Kasar")) {
            this.ukuranGiling = ukuranGiling;
        } else {
            System.out.println("Ukuran giling tidak valid!");
        }
    }

    @Override
    public void tampilkanInfo() {
        System.out.printf("[Kopi Bubuk]   Nama: %-15s | Asal: %-10s | Harga: Rp%d/kg | Giling: %s%n",
                this.getNamaKopi(), this.getAsalDaerah(), this.getHarga(), this.ukuranGiling);
    }

    @Override
    public void caraPenggunaan() {
        System.out.println("-> Info: Kopi bubuk langsung diseduh, simpan di wadah kedap udara.");
    }
    
    @Override
    public void hitungDiskon() {
        System.out.println("-> Diskon: tidak ada, harga kopi bubuk sudah harga promo.");
    }

    @Override
    public void beriRating(int bintang) {
        System.out.println("-> [ULASAN] Kopi bubuk ini mendapat rating " + bintang + "/5 Bintang.");
    }
}
