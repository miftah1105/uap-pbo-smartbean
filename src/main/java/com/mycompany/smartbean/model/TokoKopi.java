package com.mycompany.smartbean.model;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.HashMap;
import java.util.Scanner;

public class TokoKopi {

    private static final String FILE_DATA = "data_toko.dat";
    private static final String NAMA_GUDANG = "Gudang Utama";
    private static final int KAPASITAS_GUDANG_KG = 500;

    private String namaToko;
    private GudangKopi gudangUtama;
    private ArrayList<ProdukKopi> daftarKopi;
    private HashMap<String, Pelanggan> dataPelanggan;

    public TokoKopi(String namaToko) {
        this.namaToko = namaToko;
        this.gudangUtama = new GudangKopi(NAMA_GUDANG, KAPASITAS_GUDANG_KG);
        this.daftarKopi = new ArrayList<>();
        this.dataPelanggan = new HashMap<>();
    }

    public void bukaToko() {
        System.out.println("\n*** Menginisialisasi sistem " + this.namaToko + " ***");
        gudangUtama.bukaGudang();
    }

    
    public void tambahKopi(ProdukKopi kopi) {
        if (adaKopi(kopi.getNamaKopi())) {
            throw new IllegalArgumentException("Kopi dengan nama itu sudah terdaftar.");
        }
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

    public Pelanggan getPelanggan(String kode) {
        return dataPelanggan.get(kode);
    }

    public boolean adaKopi(String nama) {
        for (ProdukKopi kopi : daftarKopi) {
            if (kopi.getNamaKopi().equalsIgnoreCase(nama)) {
                return true;
            }
        }
        return false;
    }

    public void hapusKopi(int index) {
        daftarKopi.remove(index);
    }

    public void ubahHarga(int index, int harga) {
        if (harga <= 0) {
            throw new IllegalArgumentException("Harga harus lebih dari nol.");
        }
        daftarKopi.get(index).setHarga(harga);
    }

    public List<ProdukKopi> getDaftarKopi() {
        return Collections.unmodifiableList(daftarKopi);
    }

    public ProdukKopi getKopi(int index) {
        return daftarKopi.get(index);
    }

    public int getJumlahKopi() {
        return daftarKopi.size();
    }

    public void simpanDataKeFile() throws IOException {
        simpanDataKeFile(FILE_DATA);
    }

    public void simpanDataKeFile(String namaFile) throws IOException {
        try (ObjectOutputStream keluar = new ObjectOutputStream(new FileOutputStream(namaFile))) {
            keluar.writeObject(this.daftarKopi);
            keluar.writeObject(this.dataPelanggan);
        }
    }

    public void muatDataDariFile() throws IOException, ClassNotFoundException {
        muatDataDariFile(FILE_DATA);
    }

    @SuppressWarnings("unchecked")
    public void muatDataDariFile(String namaFile) throws IOException, ClassNotFoundException {
        File file = new File(namaFile);
        if (!file.exists()) {
            return;
        }
        try (ObjectInputStream masuk = new ObjectInputStream(new FileInputStream(file))) {
            this.daftarKopi = (ArrayList<ProdukKopi>) masuk.readObject();
            this.dataPelanggan = (HashMap<String, Pelanggan>) masuk.readObject();
            ProdukKopi.totalKopiBerhasilDibuat = this.daftarKopi.size();
        }
    }

    public void bacaLogTransaksi() {
        System.out.println("\n--- Riwayat Log Transaksi ---");
        File fileLog = new File("log_transaksi.txt");
        if (!fileLog.exists()) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        try (Scanner baca = new Scanner(fileLog)) {
            while (baca.hasNextLine()) {
                System.out.println(baca.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Gagal membuka file log.");
        }
    }
}
