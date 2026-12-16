package com.mycompany.smartbean;

public class Pelanggan {
    private String kode;
    private String nama;

    public Pelanggan(String kode, String nama) {
        this.kode = kode;
        this.nama = nama;
    }

    public String getKode() { return this.kode; }
    public String getNama() { return this.nama; }
}