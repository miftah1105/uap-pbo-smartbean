package com.mycompany.smartbean.controller;

import com.mycompany.smartbean.model.KopiBubuk;
import com.mycompany.smartbean.model.KopiMentah;
import com.mycompany.smartbean.model.KopiSangrai;
import com.mycompany.smartbean.model.ProdukKopi;
import com.mycompany.smartbean.model.TokoKopi;
import com.mycompany.smartbean.view.DialogHelper;
import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

public class KopiController {

    private static final String STYLE_ERROR = "-fx-border-color: red;";
    private static final String POLA_ANGKA = "\\d+";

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

    private TokoKopi toko;

    @FXML
    public void initialize() {
        cbAsal.getItems().addAll("Aceh", "Lampung", "Sulawesi", "Bali", "Jawa", "Flores");
    }

    public void setToko(TokoKopi toko) {
        this.toko = toko;
        toko.bukaToko();
        muatData();
        tampilkanDaftar();
    }

    private void muatData() {
        try {
            toko.muatDataDariFile();
        } catch (IOException | ClassNotFoundException e) {
            tampilkanError("Gagal Memuat Data", e.getMessage());
        }
        if (toko.getJumlahKopi() == 0) {
            isiDataAwal();
        }
    }

    private void isiDataAwal() {
        try {
            toko.tambahKopi(new KopiSangrai("Arabika Gayo", "Aceh", 150000, "Medium"));
            toko.tambahKopi(new KopiMentah("Robusta Lampung", "Lampung", 90000, 60));
            toko.tambahKopi(new KopiBubuk("Toraja", "Sulawesi", 120000, "Halus"));
        } catch (Exception e) {
            tampilkanError("Data Awal", e.getMessage());
        }
    }

    private void simpanData() {
        try {
            toko.simpanDataKeFile();
        } catch (IOException e) {
            tampilkanError("Gagal Menyimpan File", e.getMessage());
        }
    }

    private void tampilkanError(String judul, String pesan) {
        DialogHelper.tampilkan(Alert.AlertType.ERROR, judul, pesan);
    }

    private int indexTerpilih() {
        int index = daftar.getSelectionModel().getSelectedIndex();
        if (index < 0) {
            DialogHelper.tampilkan(Alert.AlertType.WARNING, "Belum Dipilih", "Pilih kopi di daftar dulu.");
        }
        return index;
    }

    private void tampilkanDaftar() {
        daftar.getItems().clear();
        for (ProdukKopi kopi : toko.getDaftarKopi()) {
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
        kolom.setStyle(STYLE_ERROR);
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
        if (inputValid()) {
            tambahKopi();
        }
    }

    private boolean inputValid() {
        String nama = tfNama.getText().trim();
        if (nama.isEmpty()) {
            tandai(tfNama, "Nama kopi wajib diisi.");
        } else if (cbAsal.getValue() == null) {
            tandai(cbAsal, "Asal daerah wajib dipilih.");
        } else if (!tfHarga.getText().trim().matches(POLA_ANGKA)) {
            tandai(tfHarga, "Harga hanya boleh berisi angka.");
        } else if (tfDetail.getText().trim().isEmpty()) {
            tandai(tfDetail, "Detail wajib diisi.");
        } else if (dpTanggal.getValue() == null) {
            tandai(dpTanggal, "Tanggal masuk wajib dipilih.");
        } else if (!chkValid.isSelected()) {
            tandai(chkValid, "Centang dulu bahwa data sudah diperiksa.");
        } else if (toko.adaKopi(nama)) {
            tandai(tfNama, "Kopi dengan nama itu sudah terdaftar.");
        } else {
            return true;
        }
        return false;
    }

    private ProdukKopi buatKopi() throws Exception {
        String nama = tfNama.getText().trim();
        String asal = cbAsal.getValue();
        String detail = tfDetail.getText().trim();
        int harga = Integer.parseInt(tfHarga.getText().trim());

        if (rbSangrai.isSelected()) {
            return new KopiSangrai(nama, asal, harga, detail);
        }
        if (rbMentah.isSelected()) {
            return new KopiMentah(nama, asal, harga, Integer.parseInt(detail));
        }
        return new KopiBubuk(nama, asal, harga, detail);
    }

    private void tambahKopi() {
        try {
            ProdukKopi kopi = buatKopi();
            kopi.setTanggalMasuk(dpTanggal.getValue());
            kopi.setCatatan(taCatatan.getText().trim());

            toko.tambahKopi(kopi);
            simpanData();
            tampilkanDaftar();
            reset();
            lblStatus.setText("Tersimpan: " + kopi.getNamaKopi());
            DialogHelper.tampilkan(Alert.AlertType.INFORMATION, "Berhasil", "Data kopi disimpan.");
        } catch (NumberFormatException e) {
            tampilkanError("Angka Tidak Valid", "Harga dan berat karung harus angka bulat yang wajar.");
        } catch (Exception e) {
            tampilkanError("Gagal Menyimpan", e.getMessage());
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
        int index = indexTerpilih();
        if (index < 0) {
            return;
        }
        String hargaLama = String.valueOf(toko.getKopi(index).getHarga());
        DialogHelper.mintaTeks("Ubah Harga", "Harga baru per kg:", hargaLama)
                .ifPresent(teks -> ubahHarga(index, teks.trim()));
    }

    private void ubahHarga(int index, String teks) {
        try {
            toko.ubahHarga(index, Integer.parseInt(teks));
            simpanData();
            tampilkanDaftar();
            lblStatus.setText("Harga diperbarui.");
        } catch (NumberFormatException e) {
            tampilkanError("Gagal", "Harga harus angka bulat.");
        } catch (IllegalArgumentException e) {
            tampilkanError("Gagal", e.getMessage());
        }
    }

    @FXML
    private void handleHapus() {
        int index = indexTerpilih();
        if (index < 0) {
            return;
        }
        String nama = toko.getKopi(index).getNamaKopi();
        if (DialogHelper.konfirmasi("Konfirmasi Hapus", "Hapus " + nama + "?")) {
            toko.hapusKopi(index);
            simpanData();
            tampilkanDaftar();
            lblStatus.setText(nama + " dihapus.");
        }
    }
}
