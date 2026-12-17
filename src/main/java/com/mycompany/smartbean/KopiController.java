package com.mycompany.smartbean;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public class KopiController {

    @FXML private TextField tfNama;
    @FXML private ComboBox<String> cbAsal;
    @FXML private TextField tfHarga;
    @FXML private RadioButton rbSangrai;
    @FXML private RadioButton rbMentah;
    @FXML private TextField tfDetail;
    @FXML private DatePicker dpTanggal;
    @FXML private TextArea taCatatan;
    @FXML private CheckBox chkValid;
    @FXML private Label lblStatus;
    @FXML private Button btnSimpan;
    @FXML private ListView<String> daftar;

    private final TokoKopi toko = new TokoKopi("SmartBean");

    @FXML
    public void initialize() {
        cbAsal.getItems().addAll("Aceh", "Lampung", "Sulawesi", "Bali", "Jawa", "Flores");
        toko.bukaToko();
        toko.muatDataDariFile();

        if (toko.getJumlahKopi() == 0) {
            try {
                toko.tambahKopi(new KopiSangrai("Arabika Gayo", "Aceh", 150000, "Medium"));
                toko.tambahKopi(new KopiMentah("Robusta Lampung", "Lampung", 90000, 60));
                toko.tambahKopi(new KopiBubuk("Toraja", "Sulawesi", 120000, "Halus"));
            } catch (Exception e) {
                DialogHelper.tampilkan(Alert.AlertType.ERROR, "Data Awal", e.getMessage());
            }
        }
        tampilkanDaftar();
    }

    private void tampilkanDaftar() {
        daftar.getItems().clear();
        for (int i = 0; i < toko.getJumlahKopi(); i++) {
            ProdukKopi kopi = toko.getKopi(i);
            daftar.getItems().add(kopi.getNamaKopi() + " (" + kopi.getAsalDaerah()
                    + ") - Rp" + kopi.getHarga() + "/kg");
        }
    }

    @FXML
    private void handleForm(ActionEvent event) {
        if (event.getSource() == btnSimpan) {
            simpan();
        } else {
            reset();
            lblStatus.setText("Form dikosongkan.");
        }
    }

    @FXML
    private void handleTombol(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            simpan();
        }
    }

    @FXML
    private void handleKlik(MouseEvent event) {
        int index = daftar.getSelectionModel().getSelectedIndex();
        if (event.getClickCount() == 2 && index >= 0) {
            ProdukKopi kopi = toko.getKopi(index);
            DialogHelper.tampilkan(Alert.AlertType.INFORMATION, "Detail Kopi",
                    "Nama: " + kopi.getNamaKopi()
                    + "\nAsal: " + kopi.getAsalDaerah()
                    + "\nHarga: Rp" + kopi.getHarga() + "/kg"
                    + "\nTanggal masuk: " + (kopi.getTanggalMasuk() == null ? "-" : kopi.getTanggalMasuk())
                    + "\nCatatan: " + (kopi.getCatatan() == null ? "-" : kopi.getCatatan()));
        }
    }

    private void tandai(Control kolom, String pesan) {
        kolom.setStyle("-fx-border-color: red;");
        lblStatus.setStyle("-fx-text-fill: red;");
        lblStatus.setText(pesan);
        DialogHelper.tampilkan(Alert.AlertType.WARNING, "Validasi Gagal", pesan);
    }

    private void hapusTanda() {
        tfNama.setStyle("");
        cbAsal.setStyle("");
        tfHarga.setStyle("");
        tfDetail.setStyle("");
        dpTanggal.setStyle("");
        chkValid.setStyle("");
        lblStatus.setStyle("");
    }

    private void simpan() {
        hapusTanda();
        String nama = tfNama.getText().trim();
        String asal = cbAsal.getValue();
        String harga = tfHarga.getText().trim();
        String detail = tfDetail.getText().trim();

        // Validasi 1: kolom kosong
        if (nama.isEmpty()) {
            tandai(tfNama, "Nama kopi wajib diisi.");
        } else if (asal == null) {
            tandai(cbAsal, "Asal daerah wajib dipilih.");
            // Validasi 2: format angka dengan Regex
        } else if (!harga.matches("\\d+")) {
            tandai(tfHarga, "Harga hanya boleh berisi angka.");
        } else if (detail.isEmpty()) {
            tandai(tfDetail, "Detail wajib diisi.");
        } else if (dpTanggal.getValue() == null) {
            tandai(dpTanggal, "Tanggal masuk wajib dipilih.");
        } else if (!chkValid.isSelected()) {
            tandai(chkValid, "Centang dulu bahwa data sudah diperiksa.");
            // Validasi 3: duplikasi data
        } else if (toko.adaKopi(nama)) {
            tandai(tfNama, "Kopi dengan nama itu sudah terdaftar.");
        } else {
            tambah(nama, asal, harga, detail);
        }
    }

    private void tambah(String nama, String asal, String teksHarga, String detail) {
        try {
            int harga = Integer.parseInt(teksHarga);
            ProdukKopi kopi;
            if (rbSangrai.isSelected()) {
                kopi = new KopiSangrai(nama, asal, harga, detail);
            } else if (rbMentah.isSelected()) {
                kopi = new KopiMentah(nama, asal, harga, Integer.parseInt(detail));
            } else {
                kopi = new KopiBubuk(nama, asal, harga, detail);
            }
            kopi.setTanggalMasuk(dpTanggal.getValue());
            kopi.setCatatan(taCatatan.getText().trim());

            toko.tambahKopi(kopi);
            toko.simpanDataKeFile();
            tampilkanDaftar();
            reset();
            lblStatus.setText("Tersimpan: " + nama);
            DialogHelper.tampilkan(Alert.AlertType.INFORMATION, "Berhasil", "Data kopi disimpan.");
        } catch (NumberFormatException e) {
            DialogHelper.tampilkan(Alert.AlertType.ERROR, "Angka Tidak Valid",
                    "Harga dan berat karung harus angka bulat yang wajar.");
        } catch (Exception e) {
            DialogHelper.tampilkan(Alert.AlertType.ERROR, "Gagal Menyimpan", e.getMessage());
        }
    }

    private void reset() {
        hapusTanda();
        tfNama.clear();
        cbAsal.setValue(null);
        tfHarga.clear();
        rbSangrai.setSelected(true);
        tfDetail.clear();
        dpTanggal.setValue(null);
        taCatatan.clear();
        chkValid.setSelected(false);
    }

    @FXML
    private void handleUbahHarga() {
        int index = daftar.getSelectionModel().getSelectedIndex();
        if (index < 0) {
            DialogHelper.tampilkan(Alert.AlertType.WARNING, "Belum Dipilih", "Pilih kopi di daftar dulu.");
            return;
        }
        ProdukKopi kopi = toko.getKopi(index);
        DialogHelper.mintaTeks("Ubah Harga", "Harga baru per kg:", String.valueOf(kopi.getHarga()))
                .ifPresent(teks -> {
                    try {
                        int harga = Integer.parseInt(teks.trim());
                        if (harga <= 0) {
                            throw new IllegalArgumentException("Harga harus lebih dari nol.");
                        }
                        kopi.setHarga(harga);
                        toko.simpanDataKeFile();
                        tampilkanDaftar();
                        lblStatus.setText("Harga diperbarui.");
                    } catch (NumberFormatException e) {
                        DialogHelper.tampilkan(Alert.AlertType.ERROR, "Gagal", "Harga harus angka bulat.");
                    } catch (IllegalArgumentException e) {
                        DialogHelper.tampilkan(Alert.AlertType.ERROR, "Gagal", e.getMessage());
                    }
                });
    }

    @FXML
    private void handleHapus() {
        int index = daftar.getSelectionModel().getSelectedIndex();
        if (index < 0) {
            DialogHelper.tampilkan(Alert.AlertType.WARNING, "Belum Dipilih", "Pilih kopi di daftar dulu.");
            return;
        }
        String nama = toko.getKopi(index).getNamaKopi();
        if (DialogHelper.konfirmasi("Konfirmasi Hapus", "Hapus " + nama + "?")) {
            toko.hapusKopi(index);
            toko.simpanDataKeFile();
            tampilkanDaftar();
            lblStatus.setText(nama + " dihapus.");
        }
    }
}
