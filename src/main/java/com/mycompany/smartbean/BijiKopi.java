package com.mycompany.smartbean;

public class BijiKopi {
    String namaKopi;
    String asalDaerah;
    int harga;

    public BijiKopi(String nama, String asal, int hargaKopi) {
        namaKopi = nama;
        asalDaerah = asal;
        harga = hargaKopi;
    }
    
    public void tampilkanInfoKopi() {
        System.out.printf("Nama: %-15s | Asal: %-12s | Harga: Rp%d/kg%n", namaKopi, asalDaerah, harga);
    }
}
