package com.mycompany.smartbean;
import java.util.Scanner;

public class SmartBean {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        BijiKopi[] daftarKopi = new BijiKopi[10];
        
        int jumlahKopi = 0;
        boolean isRunning = true;
        
        System.out.println("Selamat Datang di SmartBean!");
        System.out.println("Toko Biji Kopi Pilihan Nusantara");
        
        while (isRunning) {
            System.out.println("\n--- MENU UTAMA ---");
            System.out.println("1. Tambah Biji Kopi");
            System.out.println("2. Lihat Daftar Biji Kopi");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu (1-3): ");

            int pilihan = scanner.nextInt();
            scanner.nextLine(); // membersihkan sisa Enter
            
            switch (pilihan) {
                case 1:
                    if (jumlahKopi < daftarKopi.length) {
                        System.out.print("Masukkan nama biji kopi: ");
                        String namaBaru = scanner.nextLine();

                        System.out.print("Masukkan asal daerah: ");
                        String asalBaru = scanner.nextLine();

                        System.out.print("Masukkan harga per kg: ");
                        
                        int hargaBaru = scanner.nextInt();
                        scanner.nextLine();

                        BijiKopi kopiBaru = new BijiKopi(namaBaru, asalBaru, hargaBaru);
                        
                        daftarKopi[jumlahKopi] = kopiBaru;
                        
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
                            
                            daftarKopi[i].tampilkanInfoKopi();
                        }
                    }
                    break;
            
                case 3:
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
