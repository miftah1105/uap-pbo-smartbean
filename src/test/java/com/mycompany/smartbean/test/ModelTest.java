package com.mycompany.smartbean.test;

import com.mycompany.smartbean.model.KopiSangrai;
import com.mycompany.smartbean.model.TokoKopi;
import java.io.File;

public class ModelTest {

    public static void main(String[] args) throws Exception {
        boolean assertAktif = false;
        assert assertAktif = true;
        if (!assertAktif) {
            String java = System.getProperty("java.home") + "/bin/java";
            new ProcessBuilder(java, "-ea", "-cp", System.getProperty("java.class.path"),
                    ModelTest.class.getName()).inheritIO().start().waitFor();
            return;
        }

        TokoKopi toko = new TokoKopi("Toko Uji");

        toko.tambahKopi(new KopiSangrai("Kintamani", "Bali", 135000, "Light"));
        assert toko.getJumlahKopi() == 1;
        System.out.println("[PASS] Tambah kopi valid");

        boolean ditolak = false;
        try {
            toko.tambahKopi(new KopiSangrai("kintamani", "Bali", 100000, "Dark"));
        } catch (IllegalArgumentException e) {
            ditolak = true;
        }
        assert ditolak;
        System.out.println("[PASS] Nama ganda ditolak");

        ditolak = false;
        try {
            toko.ubahHarga(0, 0);
        } catch (IllegalArgumentException e) {
            ditolak = true;
        }
        assert ditolak;
        System.out.println("[PASS] Harga nol ditolak");

        ditolak = false;
        try {
            toko.getDaftarKopi().clear();
        } catch (UnsupportedOperationException e) {
            ditolak = true;
        }
        assert ditolak;
        System.out.println("[PASS] Daftar read-only");

        File file = File.createTempFile("uji", ".dat");
        toko.simpanDataKeFile(file.getPath());
        TokoKopi tokoBaru = new TokoKopi("Toko Uji 2");
        tokoBaru.muatDataDariFile(file.getPath());
        assert tokoBaru.getJumlahKopi() == 1;
        assert tokoBaru.getKopi(0).getNamaKopi().equals("Kintamani");
        file.delete();
        System.out.println("[PASS] Simpan dan muat file");

        System.out.println("Semua pengujian selesai.");
    }
}
