package com.mycompany.ekskulbasket1.main;

import com.mycompany.ekskulbasket1.service.AnggotaService;
import java.util.Scanner;

public class Main_fixed {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AnggotaService service = new AnggotaService();
        int pilihan = 0;

        do {
            System.out.println("=======================================");
            System.out.println("     SELAMAT DATANG DI SISTEM          ");
            System.out.println("     EKSKUL BASKET SEKOLAH             ");
            System.out.println("     SMA 11 SAMARINDA                  ");
            System.out.println("=======================================");
            System.out.println("+-------------------------------------+");
            System.out.println("|              MENU PILIHAN           |");
            System.out.println("+-------------------------------------+");
            System.out.println("| 1 | Tambah Pemain                   |");
            System.out.println("| 2 | Lihat Daftar Pemain             |");
            System.out.println("| 3 | Tambah Pelatih                  |");
            System.out.println("| 4 | Lihat Daftar Pelatih            |");
            System.out.println("| 5 | Ubah Data Anggota               |");
            System.out.println("| 6 | Hapus Anggota                   |");
            System.out.println("| 7 | Cari Anggota                    |");
            System.out.println("| 8 | Keluar                          |");
            System.out.println("+-------------------------------------+");
            System.out.print("Pilih menu (1-8): ");

            try {
                pilihan = Integer.parseInt(sc.nextLine());
                switch (pilihan) {
                    case 1 -> service.tambahPemain();
                    case 2 -> service.tampilPemain();
                    case 3 -> service.tambahPelatih();
                    case 4 -> service.tampilPelatih();
                    case 5 -> service.update();
                    case 6 -> service.hapus();
                    case 7 -> service.cari();
                    case 8 -> {
                        System.out.println("\n================================");
                        System.out.println(" TERIMA KASIH TELAH MENGGUNAKAN ");
                        System.out.println(" SISTEM EKSKUL BASKET SEKOLAH   ");
                        System.out.println("================================");
                    }
                    default -> System.out.println("Pilihan tidak valid. Silakan pilih 1-8.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka!");
            }

        } while (pilihan != 8);

        sc.close();
    }
}