# SmartBean

Aplikasi toko kopi berbasis JavaFX untuk mengelola data kopi: tambah, ubah harga,
hapus, dan lihat detail. Data disimpan ke file (serialization).

## Arsitektur MVC

| Paket | Isi |
|---|---|
| `model` | Data dan aturan bisnis (`TokoKopi`, `ProdukKopi`, dll), bebas JavaFX |
| `view` | `DialogHelper` dan `FormKopi.fxml` (di folder resources) |
| `controller` | `KopiController`, penghubung View dan Model |
| `test` | `ModelTest` untuk menguji Model |

## Prasyarat

- JDK 26
- JavaFX 17.0.2 (diunduh otomatis oleh Maven)
- NetBeans

## Cara Menjalankan

- Aplikasi: klik kanan `Launcher.java`, pilih **Run File**.
- Pengujian: klik kanan `ModelTest.java`, pilih **Run File** (assert aktif dengan `-ea`).
