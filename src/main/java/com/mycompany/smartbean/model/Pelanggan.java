package com.mycompany.smartbean.model;

import java.io.Serializable;

public class Pelanggan implements Serializable {
    private static final long serialVersionUID = 1L;

    private String kode;
    private String nama;

    public Pelanggan(String kode, String nama) {
        this.kode = kode;
        this.nama = nama;
    }

    public String getKode() {
        return this.kode;
    }

    public String getNama() {
        return this.nama;
    }
}
