package com.mycompany.smartbean;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SmartBeanFx extends Application {

    @Override
    public void start(Stage stage) {
        TokoKopi toko = new TokoKopi("SmartBean");
        toko.bukaToko();
        toko.muatDataDariFile();

        if (toko.getJumlahKopi() == 0) {
            try {
                toko.tambahKopi(new KopiSangrai("Arabika Gayo", "Aceh", 150000, "Medium"));
                toko.tambahKopi(new KopiMentah("Robusta Lampung", "Lampung", 90000, 60));
                toko.tambahKopi(new KopiBubuk("Toraja", "Sulawesi", 120000, "Halus"));
            } catch (Exception e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
        }

        Label judul = new Label("SmartBean - Toko Kopi");

        TextField inputKode = new TextField();
        inputKode.setPromptText("Kode pelanggan");

        TextField inputNama = new TextField();
        inputNama.setPromptText("Nama pelanggan");

        Button btnTambah = new Button("Tambah Pelanggan");
        Button btnLihat = new Button("Lihat Kopi");
        Button btnSimpan = new Button("Simpan");

        TextArea hasil = new TextArea();
        hasil.setEditable(false);

        btnTambah.setOnAction(e -> {
            String kode = inputKode.getText().trim();
            String nama = inputNama.getText().trim();

            if (kode.isEmpty() || nama.isEmpty()) {
                hasil.setText("Kode dan nama wajib diisi.");
            } else if (toko.getPelanggan(kode) != null) {
                hasil.setText("Kode sudah terdaftar.");
            } else {
                toko.tambahPelanggan(new Pelanggan(kode, nama));
                hasil.setText("Pelanggan " + nama + " ditambahkan.");
                inputKode.clear();
                inputNama.clear();
            }
        });

        btnLihat.setOnAction(e -> {
            hasil.clear();
            for (int i = 0; i < toko.getJumlahKopi(); i++) {
                ProdukKopi kopi = toko.getKopi(i);
                hasil.appendText((i + 1) + ". " + kopi.getNamaKopi()
                        + " - Rp" + kopi.getHarga() + "/kg\n");
            }
        });

        btnSimpan.setOnAction(e -> {
            toko.simpanDataKeFile();
            hasil.setText("Perintah simpan dijalankan, cek Output.");
        });

        HBox tombol = new HBox(10, btnTambah, btnLihat, btnSimpan);

        VBox root = new VBox(10, judul, inputKode, inputNama, tombol, hasil);
        root.setPadding(new Insets(15));

        Scene scene = new Scene(root, 450, 400);
        stage.setTitle("SmartBean");
        stage.setScene(scene);
        stage.show();
    }
}
