package com.mycompany.smartbean;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SmartBean {

    // Langkah 10: satu method cari, melempar custom exception
    public static void cariKopi(String nama, ArrayList<ProdukKopi> daftarKopi) throws KopiTidakDitemukanException {
        System.out.println("Mencari biji kopi dengan nama: " + nama);
        boolean ditemukan = false;
        for (int i = 0; i < daftarKopi.size(); i++) {
            if (daftarKopi.get(i).getNamaKopi().equalsIgnoreCase(nama)) {
                daftarKopi.get(i).tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) {
            throw new KopiTidakDitemukanException("Gagal: Biji kopi dengan nama '" + nama + "' tidak terdaftar di sistem.");
        }
    }

    public static void simulasiPenggunaan(ProdukKopi item) {
        item.caraPenggunaan();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Langkah 6: ArrayList dan HashMap
        ArrayList<ProdukKopi> daftarKopi = new ArrayList<>();
        HashMap<String, String> dataPelanggan = new HashMap<>();

        boolean isRunning = true;

        System.out.println("Selamat Datang di SmartBean!");
        System.out.println("Toko Biji Kopi Pilihan Nusantara");

        while (isRunning) {
            // Langkah 7: menu 5 pilihan
            System.out.println("\n--- MENU UTAMA ---");
            System.out.println("1. Tambah Biji Kopi");
            System.out.println("2. Lihat Daftar Biji Kopi");
            System.out.println("3. Cari Biji Kopi (Demo Custom Exception)");
            System.out.println("4. Kelola Pelanggan (Demo HashMap)");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu (1-5): ");

            // Langkah 8: semua logika dari input pilihan masuk blok try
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

                        // Langkah 9: .add() menggantikan assignment array
                        if (jenis == 1) {
                            System.out.print("Masukkan tingkat sangrai (Light/Medium/Dark): ");
                            String tingkat = scanner.nextLine();
                            daftarKopi.add(new KopiSangrai(namaBaru, asalBaru, hargaBaru, tingkat));
                        } else if (jenis == 2) {
                            System.out.print("Masukkan berat karung (kg): ");
                            int berat = scanner.nextInt();
                            scanner.nextLine();
                            daftarKopi.add(new KopiMentah(namaBaru, asalBaru, hargaBaru, berat));
                        } else {
                            System.out.print("Masukkan ukuran giling (Halus/Sedang/Kasar): ");
                            String giling = scanner.nextLine();
                            daftarKopi.add(new KopiBubuk(namaBaru, asalBaru, hargaBaru, giling));
                        }

                        System.out.println("Biji kopi berhasil ditambahkan! (Total: " + daftarKopi.size() + ")");
                        break;

                    case 2:
                        System.out.println("\n--- Daftar Biji Kopi ---");
                        if (daftarKopi.isEmpty()) {
                            System.out.println("Belum ada biji kopi.");
                        } else {
                            for (int i = 0; i < daftarKopi.size(); i++) {
                                ProdukKopi kopi = daftarKopi.get(i);
                                System.out.print((i + 1) + ". ");
                                kopi.tampilkanInfo();
                                simulasiPenggunaan(kopi);
                                kopi.hitungDiskon();

                                if (kopi instanceof DapatDikirim) {
                                    ((DapatDikirim) kopi).prosesKirim();
                                }
                                if (kopi instanceof DapatDinilai) {
                                    ((DapatDinilai) kopi).beriRating(5);
                                }
                                System.out.println();
                            }
                            System.out.println("* Total Biji Kopi: " + daftarKopi.size());
                        }
                        System.out.print("Tekan Enter untuk melanjutkan...");
                        scanner.nextLine();
                        break;

                    case 3:
                        // Langkah 12: try-catch-finally
                        System.out.println("\n-- Fitur Cari Biji Kopi --");
                        System.out.print("Masukkan nama: ");
                        String kataKunci = scanner.nextLine();

                        try {
                            cariKopi(kataKunci, daftarKopi);
                        } catch (KopiTidakDitemukanException e) {
                            System.out.println("Peringatan: " + e.getMessage());
                        } finally {
                            System.out.println("-> Sesi pencarian selesai dieksekusi.");
                        }
                        System.out.print("Tekan Enter untuk melanjutkan...");
                        scanner.nextLine();
                        break;

                    case 4:
                        // Langkah 13: HashMap pelanggan
                        System.out.println("\n-- Kelola Pelanggan (HashMap) --");
                        System.out.println("1. Tambah Pelanggan Baru");
                        System.out.println("2. Cari Pelanggan via Kode");
                        System.out.println("3. Tampilkan Semua Pelanggan");
                        System.out.print("Pilih: ");
                        int menuPelanggan = scanner.nextInt();
                        scanner.nextLine();

                        if (menuPelanggan == 1) {
                            System.out.print("Masukkan Kode Pelanggan (sebagai Key): ");
                            String kode = scanner.nextLine();
                            System.out.print("Masukkan Nama Pelanggan (sebagai Value): ");
                            String nama = scanner.nextLine();

                            dataPelanggan.put(kode, nama);
                            System.out.println("Berhasil menambahkan pelanggan!");
                        } else if (menuPelanggan == 2) {
                            System.out.print("Masukkan Kode yang dicari: ");
                            String cariKode = scanner.nextLine();

                            if (dataPelanggan.containsKey(cariKode)) {
                                System.out.println("Ditemukan! Nama: " + dataPelanggan.get(cariKode));
                            } else {
                                System.out.println("Pelanggan dengan kode tersebut tidak terdaftar.");
                            }
                        } else if (menuPelanggan == 3) {
                            System.out.println("Total Pelanggan Terdaftar: " + dataPelanggan.size());
                            for (String kunci : dataPelanggan.keySet()) {
                                System.out.println("- Kode: " + kunci + " | Nama: " + dataPelanggan.get(kunci));
                            }
                        } else {
                            System.out.println("Pilihan tidak valid.");
                        }
                        break;

                    case 5:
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