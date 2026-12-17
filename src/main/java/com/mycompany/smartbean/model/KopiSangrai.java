package com.mycompany.smartbean.model;

public class KopiSangrai extends ProdukKopi implements DapatDikirim, DapatDinilai {
    private String tingkatSangrai;

    public KopiSangrai(String namaKopi, String asalDaerah, int harga, String tingkatSangrai) throws Exception {
        super(namaKopi, asalDaerah, harga);
        if (tingkatSangrai.isBlank()) throw new Exception("Tingkat sangrai tidak boleh kosong!");
        this.tingkatSangrai = tingkatSangrai;
    }

    public String getTingkatSangrai() {
        return this.tingkatSangrai;
    }

    public void setTingkatSangrai(String tingkatSangrai) {
        this.tingkatSangrai = tingkatSangrai;
    }

    @Override
    public void tampilkanInfo() {
        System.out.printf("[Kopi Sangrai] Nama: %-15s | Asal: %-10s | Harga: Rp%d/kg | Sangrai: %s%n",
                this.getNamaKopi(), this.getAsalDaerah(), this.getHarga(), this.tingkatSangrai);
    }

    @Override
    public void caraPenggunaan() {
        System.out.println("-> Info: Kopi sangrai digiling dulu, lalu langsung diseduh.");
    }
    
    @Override
    public void hitungDiskon() {
        System.out.println("-> Diskon: 10% untuk pembelian di atas 5 kg.");
    }

    @Override
    public void prosesKirim() {
        System.out.println("-> [PROSES KIRIM] Kopi sangrai dikemas kedap udara lalu dikirim via kurir.");
    }

    @Override
    public void beriRating(int bintang) {
        System.out.println("-> [ULASAN] Kopi sangrai ini mendapat rating " + bintang + "/5 Bintang.");
    }
}