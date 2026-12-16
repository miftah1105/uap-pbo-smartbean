package com.mycompany.smartbean;
import java.util.Scanner;

public class SmartBean {
    
    public static void cariKopi(String nama, ProdukKopi[] daftarKopi, int jumlahKopi) {
        System.out.println("Mencari biji kopi dengan nama: " + nama);
        boolean ditemukan = false;
        for (int i = 0; i < jumlahKopi; i++) {
            if (daftarKopi[i].getNamaKopi().equalsIgnoreCase(nama)) {
                System.out.print("- Ditemukan: ");
                daftarKopi[i].tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) System.out.println("Biji kopi tidak ditemukan.");
    }

    public static void cariKopi(int hargaMaks, ProdukKopi[] daftarKopi, int jumlahKopi) {
        System.out.println("Mencari biji kopi dengan harga maksimal: Rp" + hargaMaks);
        boolean ditemukan = false;
        for (int i = 0; i < jumlahKopi; i++) {
            if (daftarKopi[i].getHarga() <= hargaMaks) {
                System.out.print("- Ditemukan: ");
                daftarKopi[i].tampilkanInfo();
                ditemukan = true;
            }
        }
        if (!ditemukan) System.out.println("Biji kopi tidak ditemukan.");
    }
    
    public static void simulasiPenggunaan(ProdukKopi item) {
        item.caraPenggunaan();
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        ProdukKopi[] daftarKopi = new ProdukKopi[10];
        
        int jumlahKopi = 0;
        boolean isRunning = true;
        
        System.out.println("Selamat Datang di SmartBean!");
        System.out.println("Toko Biji Kopi Pilihan Nusantara");
        
        while (isRunning) {
            System.out.println("1. Tambah Biji Kopi");
            System.out.println("2. Lihat Daftar Biji Kopi");
            System.out.println("3. Cari Biji Kopi");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu (1-4): ");

            int pilihan = scanner.nextInt();
            scanner.nextLine(); // membersihkan sisa Enter
            
            switch (pilihan) {
                case 1:
                    if (jumlahKopi < daftarKopi.length) {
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
                        daftarKopi[jumlahKopi] = new KopiSangrai(namaBaru, asalBaru, hargaBaru, tingkat);
                    } else if (jenis == 2) {
                        System.out.print("Masukkan berat karung (kg): ");
                        int berat = scanner.nextInt();
                        scanner.nextLine();
                        daftarKopi[jumlahKopi] = new KopiMentah(namaBaru, asalBaru, hargaBaru, berat);
                    } else {
                        System.out.print("Masukkan ukuran giling (Halus/Sedang/Kasar): ");
                        String giling = scanner.nextLine();
                        daftarKopi[jumlahKopi] = new KopiBubuk(namaBaru, asalBaru, hargaBaru, giling);
                    }

                    jumlahKopi++;
                    System.out.println("Biji kopi berhasil ditambahkan!");
                    } else {
                    System.out.println("Rak penuh!");
                }
                break;
                    
                case 2:
                    if (jumlahKopi == 0) {
                        System.out.println("Belum ada biji kopi.");
                    } else {
                        for (int i = 0; i < jumlahKopi; i++) {
                            System.out.print((i + 1) + ". ");
                            daftarKopi[i].tampilkanInfo();
                            simulasiPenggunaan(daftarKopi[i]);
                            
                            daftarKopi[i].hitungDiskon();

                            if (daftarKopi[i] instanceof DapatDikirim) {
                                DapatDikirim itemKirim = (DapatDikirim) daftarKopi[i];
                                itemKirim.prosesKirim();
                            }
                            
                            if (daftarKopi[i] instanceof DapatDinilai) {
                            DapatDinilai itemNilai = (DapatDinilai) daftarKopi[i];
                            itemNilai.beriRating(5);
                            }
                            System.out.println();
                        }
                        
                        System.out.println("\n* Total Biji Kopi yang Terdaftar: " + ProdukKopi.totalKopiBerhasilDibuat);
                    }
                    System.out.print("Tekan Enter untuk melanjutkan...");
                    scanner.nextLine();
                break;
            
                case 3:
                    System.out.println("\n-- Fitur Cari Biji Kopi --");
                    System.out.println("1. Cari berdasarkan Nama (String)");
                    System.out.println("2. Cari berdasarkan Harga Maksimal (Integer)");
                    System.out.print("Pilih (1/2): ");
                    int modeCari = scanner.nextInt();
                    scanner.nextLine();

                    if (modeCari == 1) {
                        System.out.print("Masukkan Nama: ");
                        String kataKunci = scanner.nextLine();
                        cariKopi(kataKunci, daftarKopi, jumlahKopi);
                    } else if (modeCari == 2) {
                        System.out.print("Masukkan Harga Maksimal: ");
                        int angkaKunci = scanner.nextInt();
                        scanner.nextLine();
                        cariKopi(angkaKunci, daftarKopi, jumlahKopi);
                    } else {
                        System.out.println("Pilihan tidak valid.");
                    }

                    System.out.print("Tekan Enter untuk melanjutkan...");
                    scanner.nextLine();
                break;
                
                case 4:
                    isRunning = false;
                    System.out.println("Terima kasih!");
                break;
                
                default:
                    System.out.println("Pilihan tidak valid!");
            } 
        } 
        scanner.close();
    }
}
