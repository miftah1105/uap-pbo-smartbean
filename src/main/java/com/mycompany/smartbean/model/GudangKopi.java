package com.mycompany.smartbean.model;

public class GudangKopi {
    private String namaGudang;
    private int kapasitasKg;

    public GudangKopi(String namaGudang, int kapasitasKg) {
        this.namaGudang = namaGudang;
        this.kapasitasKg = kapasitasKg;
    }

    public void bukaGudang() {
        System.out.println("-> [" + this.namaGudang + "] dibuka. Kapasitas: " + this.kapasitasKg + " kg.");
    }
}
