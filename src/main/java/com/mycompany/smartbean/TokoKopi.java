package com.mycompany.smartbean;

import java.util.ArrayList;
import java.util.HashMap;

public class TokoKopi {
    private String namaToko;
    
    private GudangKopi gudangUtama;
    
    private ArrayList<ProdukKopi> daftarKopi;
    private HashMap<String, Pelanggan> dataPelanggan;

    public TokoKopi(String namaToko) {
        this.namaToko = namaToko;
        
        this.gudangUtama = new GudangKopi("Gudang Utama", 500);
        
        this.daftarKopi = new ArrayList<>();
        this.dataPelanggan = new HashMap<>();
    }
    
    public void bukaToko() {
        System.out.println("\n*** Menginisialisasi sistem " + this.namaToko + " ***");
        gudangUtama.bukaGudang();
    }

    public void tambahKopi(ProdukKopi kopi) {
        daftarKopi.add(kopi);
        System.out.println("Biji kopi berhasil ditambahkan! (Total: " + daftarKopi.size() + ")");
    }

    public void tambahPelanggan(Pelanggan p) {
        dataPelanggan.put(p.getKode(), p);
        System.out.println("Berhasil menambahkan pelanggan: " + p.getNama());
    }

    public void lihatSemuaKopi() {
        if (daftarKopi.isEmpty()) {
            System.out.println("Belum ada biji kopi.");
            return;
        }
        for (int i = 0; i < daftarKopi.size(); i++) {
            ProdukKopi kopi = daftarKopi.get(i);
            System.out.print((i + 1) + ". ");
            kopi.tampilkanInfo();
            kopi.caraPenggunaan();
            kopi.hitungDiskon();

        if (kopi instanceof DapatDikirim) {
            ((DapatDikirim) kopi).prosesKirim();
        }
        if (kopi instanceof DapatDinilai) {
            ((DapatDinilai) kopi).beriRating(5);
        }
        System.out.println();
        }
    }
    
    public void cariKopi(String nama) throws KopiTidakDitemukanException {
        System.out.println("Mencari biji kopi dengan nama: " + nama);
        boolean ditemukan = false;
        for (ProdukKopi kopi : daftarKopi) {
            if (kopi.getNamaKopi().equalsIgnoreCase(nama)) {
                kopi.tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            throw new KopiTidakDitemukanException("Gagal: Biji kopi '" + nama + "' tidak terdaftar.");
        }
    }

    public void cariPelanggan(String kode) {
        if (dataPelanggan.containsKey(kode)) {
            System.out.println("Ditemukan! Nama: " + dataPelanggan.get(kode).getNama());
        } else {
            System.out.println("Pelanggan dengan kode tersebut tidak terdaftar.");
        }
    }

    public void lihatSemuaPelanggan() {
        System.out.println("Total Pelanggan Terdaftar: " + dataPelanggan.size());
        for (Pelanggan p : dataPelanggan.values()) {
            System.out.println("- Kode: " + p.getKode() + " | Nama: " + p.getNama());
        }
    }

    public Pelanggan getPelanggan(String kode) { return dataPelanggan.get(kode); }
    public ProdukKopi getKopi(int index) { return daftarKopi.get(index); }
    public int getJumlahKopi() { return daftarKopi.size(); }
}
