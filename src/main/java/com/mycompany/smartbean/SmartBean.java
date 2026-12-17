package com.mycompany.smartbean;

import com.mycompany.smartbean.model.Pelanggan;
import com.mycompany.smartbean.model.TokoKopi;
import com.mycompany.smartbean.model.KopiMentah;
import com.mycompany.smartbean.model.TransaksiPembelian;
import com.mycompany.smartbean.model.KopiTidakDitemukanException;
import com.mycompany.smartbean.model.KopiSangrai;
import com.mycompany.smartbean.model.KopiBubuk;
import com.mycompany.smartbean.model.ProdukKopi;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SmartBean {

    public static void simulasiPenggunaan(ProdukKopi item) {
        item.caraPenggunaan();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        TokoKopi toko = new TokoKopi("SmartBean");
        toko.bukaToko();

        try {
            toko.muatDataDariFile();
        } catch (Exception e) {
            System.out.println("[ERROR] Gagal memuat data: " + e.getMessage());
        }

        if (toko.getJumlahKopi() == 0) {

            try {
                toko.tambahKopi(new KopiSangrai("Arabika Gayo", "Aceh", 150000, "Medium"));
                toko.tambahKopi(new KopiMentah("Robusta Lampung", "Lampung", 90000, 60));
                toko.tambahKopi(new KopiBubuk("Toraja", "Sulawesi", 120000, "Halus"));
            } catch (Exception e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
            toko.tambahPelanggan(new Pelanggan("P01", "Andi"));
            toko.tambahPelanggan(new Pelanggan("P02", "Sari"));
        }

        boolean isRunning = true;

        System.out.println("Selamat Datang di SmartBean!");
        System.out.println("Toko Biji Kopi Pilihan Nusantara");

        while (isRunning) {
            System.out.println("\n--- MENU UTAMA ---");
            System.out.println("1. Tambah Biji Kopi");
            System.out.println("2. Lihat Daftar Biji Kopi");
            System.out.println("3. Cari Biji Kopi (Demo Custom Exception)");
            System.out.println("4. Kelola Pelanggan (Demo HashMap)");
            System.out.println("5. Pembelian (Demo Association)");
            System.out.println("6. Baca Log Transaksi");
            System.out.println("7. Simpan & Keluar");
            System.out.print("Pilih menu (1-7): ");

            try {
                int pilihan = scanner.nextInt();
                scanner.nextLine();

                switch (pilihan) {
                    case 1:
                        System.out.println("\n-- Pilih Jenis Kopi --");
                        System.out.println("1. Kopi Sangrai");
                        System.out.println("2. Kopi Mentah");
                        System.out.println("3. Kopi Bubuk");
                        System.out.print("Pilihan (1/2/3): ");
                        int jenis = scanner.nextInt();
                        scanner.nextLine();

                        if (jenis < 1 || jenis > 3) {
                            System.out.println("Pilihan tidak valid.");
                            break;
                        }

                        System.out.print("Masukkan nama biji kopi: ");
                        String namaBaru = scanner.nextLine();
                        System.out.print("Masukkan asal daerah: ");
                        String asalBaru = scanner.nextLine();
                        System.out.print("Masukkan harga per kg: ");
                        int hargaBaru = scanner.nextInt();
                        scanner.nextLine();

                        if (jenis == 1) {
                            System.out.print("Masukkan tingkat sangrai (Light/Medium/Dark): ");
                            String tingkat = scanner.nextLine();
                            toko.tambahKopi(new KopiSangrai(namaBaru, asalBaru, hargaBaru, tingkat));
                        } else if (jenis == 2) {
                            System.out.print("Masukkan berat karung (kg): ");
                            int berat = scanner.nextInt();
                            scanner.nextLine();
                            toko.tambahKopi(new KopiMentah(namaBaru, asalBaru, hargaBaru, berat));
                        } else {
                            System.out.print("Masukkan ukuran giling (Halus/Sedang/Kasar): ");
                            String giling = scanner.nextLine();
                            toko.tambahKopi(new KopiBubuk(namaBaru, asalBaru, hargaBaru, giling));
                        }
                        break;

                    case 2:
                        System.out.println("\n--- Daftar Biji Kopi ---");
                        toko.lihatSemuaKopi();
                        System.out.print("Tekan Enter untuk melanjutkan...");
                        scanner.nextLine();
                        break;

                    case 3:
                        System.out.println("\n-- Fitur Cari Biji Kopi --");
                        System.out.print("Masukkan nama: ");
                        String kataKunci = scanner.nextLine();

                        try {
                            toko.cariKopi(kataKunci);
                        } catch (KopiTidakDitemukanException e) {
                            System.out.println("Peringatan: " + e.getMessage());
                        } finally {
                            System.out.println("-> Sesi pencarian selesai dieksekusi.");
                        }
                        System.out.print("Tekan Enter untuk melanjutkan...");
                        scanner.nextLine();
                        break;

                    case 4:
                        System.out.println("\n-- Kelola Pelanggan --");
                        System.out.println("1. Tambah Pelanggan Baru");
                        System.out.println("2. Cari Pelanggan via Kode");
                        System.out.println("3. Tampilkan Semua Pelanggan");
                        System.out.print("Pilih: ");
                        int menuPelanggan = scanner.nextInt();
                        scanner.nextLine();

                        if (menuPelanggan == 1) {
                            System.out.print("Masukkan Kode Pelanggan: ");
                            String kode = scanner.nextLine();
                            System.out.print("Masukkan Nama Pelanggan: ");
                            String nama = scanner.nextLine();
                            toko.tambahPelanggan(new Pelanggan(kode, nama));
                        } else if (menuPelanggan == 2) {
                            System.out.print("Masukkan Kode yang dicari: ");
                            String cariKode = scanner.nextLine();
                            toko.cariPelanggan(cariKode);
                        } else if (menuPelanggan == 3) {
                            toko.lihatSemuaPelanggan();
                        } else {
                            System.out.println("Pilihan tidak valid.");
                        }
                        break;

                    case 5:
                        System.out.println("\n-- Sistem Pembelian --");
                        System.out.print("Masukkan Kode Pelanggan: ");
                        Pelanggan pembeli = toko.getPelanggan(scanner.nextLine());

                        if (pembeli == null) {
                            System.out.println("Gagal: Pelanggan belum terdaftar!");
                        } else if (toko.getJumlahKopi() == 0) {
                            System.out.println("Gagal: Belum ada kopi yang bisa dibeli.");
                        } else {
                            toko.lihatSemuaKopi();
                            System.out.print("Pilih nomor kopi: ");
                            int nomor = scanner.nextInt() - 1;
                            scanner.nextLine();

                            if (nomor >= 0 && nomor < toko.getJumlahKopi()) {
                                TransaksiPembelian.prosesBeli(pembeli, toko.getKopi(nomor));
                            } else {
                                System.out.println("Nomor kopi tidak valid!");
                            }
                        }
                        break;

                    case 6:
                        toko.bacaLogTransaksi();
                        break;

                    case 7:
                        toko.simpanDataKeFile();
                        isRunning = false;
                        System.out.println("Terima kasih!");
                        break;

                    default:
                        System.out.println("Pilihan tidak valid!");
                }
            } catch (InputMismatchException e) {
                System.out.println("\n[FATAL ERROR] Input tidak valid! Anda harus memasukkan angka.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("\n[ERROR SISTEM] Terjadi kegagalan: " + e.getMessage());
            }
        }

        scanner.close();
    }
}
