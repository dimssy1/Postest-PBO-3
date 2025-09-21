package com.mycompany.ekskulbasket1.service;

import com.mycompany.ekskulbasket1.model.Pemain;
import com.mycompany.ekskulbasket1.model.Pelatih;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AnggotaService {
    private final List<Pemain> pemainList = new ArrayList<>();
    private final List<Pelatih> pelatihList = new ArrayList<>();
    private final Scanner input = new Scanner(System.in);

    // ============== TAMBAH DATA ==============
    public void tambah() {
        System.out.println("Tambah Data:");
        System.out.println("1. Pemain");
        System.out.println("2. Pelatih");
        System.out.print("Pilih jenis anggota (1/2): ");
        String pilihan = input.nextLine();

        if (pilihan.equals("1")) {
            tambahPemain();
        } else if (pilihan.equals("2")) {
            tambahPelatih();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public void tambahPemain() {
        try {
            System.out.print("Masukkan ID Pemain: ");
            int id = Integer.parseInt(input.nextLine());
            if (cariPemainById(id) != null) {
                System.out.println("ID Pemain sudah ada!");
                return;
            }
            System.out.print("Masukkan Nama Pemain: ");
            String nama = input.nextLine();
            System.out.print("Masukkan Kelas: ");
            String kelas = input.nextLine();
            System.out.print("Masukkan Posisi: ");
            String posisi = input.nextLine();

            Pemain p = new Pemain(id, nama, kelas, posisi);
            pemainList.add(p);
            System.out.println("Pemain berhasil ditambahkan.");
        } catch (NumberFormatException e) {
            System.out.println("ID harus berupa angka!");
        }
    }

    public void tambahPelatih() {
        try {
            System.out.print("Masukkan ID Pelatih: ");
            int id = Integer.parseInt(input.nextLine());
            if (cariPelatihById(id) != null) {
                System.out.println("ID Pelatih sudah ada!");
                return;
            }
            System.out.print("Masukkan Nama Pelatih: ");
            String nama = input.nextLine();
            System.out.print("Masukkan Spesialisasi: ");
            String spesialisasi = input.nextLine();
            Pelatih c = new Pelatih(id, nama, spesialisasi);
            pelatihList.add(c);
            System.out.println("Pelatih berhasil ditambahkan.");
        } catch (NumberFormatException e) {
            System.out.println("ID harus berupa angka!");
        }
    }

    // ============== TAMPIL DATA ==============
    public void tampilPemain() {
        System.out.println("\nDaftar Pemain:");
        if (pemainList.isEmpty()) {
            System.out.println("Belum ada data pemain.");
        } else {
            for (Pemain p : pemainList) {
                System.out.println(p.tampilInfo());
            }
        }
    }
    
    public void tampilPelatih() {
    System.out.println("\nDaftar Pelatih:");
    if (pelatihList.isEmpty()) {
        System.out.println("Belum ada data pelatih.");
    } else {
        for (Pelatih c : pelatihList) {
            System.out.println(c.tampilInfo());
        }
    }
}
    

    // ============== UPDATE DATA ==============
    public void update() {
        System.out.println("Update Data:");
        System.out.println("1. Pemain");
        System.out.println("2. Pelatih");
        System.out.print("Pilih jenis anggota (1/2): ");
        String pilihan = input.nextLine();

        if (pilihan.equals("1")) {
            updatePemain();
        } else if (pilihan.equals("2")) {
            updatePelatih();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public void updatePemain() {
        try {
            System.out.print("Masukkan ID Pemain: ");
            int id = Integer.parseInt(input.nextLine());
            Pemain p = cariPemainById(id);
            if (p == null) {
                System.out.println("Pemain tidak ditemukan.");
                return;
            }

            System.out.print("Nama baru (kosongkan jika tidak diubah): ");
            String nama = input.nextLine();
            if (!nama.isBlank()) p.setNama(nama);

            System.out.print("Kelas baru (kosongkan jika tidak diubah): ");
            String kelas = input.nextLine();
            if (!kelas.isBlank()) p.setKelas(kelas);

            System.out.print("Posisi baru (kosongkan jika tidak diubah): ");
            String posisi = input.nextLine();
            if (!posisi.isBlank()) p.setPosisi(posisi);

            System.out.println("Data pemain berhasil diperbarui.");
        } catch (NumberFormatException e) {
            System.out.println("ID harus berupa angka!");
        }
    }

    public void updatePelatih() {
        try {
            System.out.print("Masukkan ID Pelatih: ");
            int id = Integer.parseInt(input.nextLine());
            Pelatih c = cariPelatihById(id);
            if (c == null) {
                System.out.println("Pelatih tidak ditemukan.");
                return;
            }

            System.out.print("Nama baru (kosongkan jika tidak diubah): ");
            String nama = input.nextLine();
            if (!nama.isBlank()) c.setNama(nama);


            System.out.print("Spesialisasi baru (kosongkan jika tidak diubah): ");
            String spesialisasi = input.nextLine();
            if (!spesialisasi.isBlank()) c.setSpesialisasi(spesialisasi);

            System.out.println("Data pelatih berhasil diperbarui.");
        } catch (NumberFormatException e) {
            System.out.println("ID harus berupa angka!");
        }
    }

    // ============== HAPUS DATA ==============
    public void hapus() {
        System.out.println("Hapus Data:");
        System.out.println("1. Pemain");
        System.out.println("2. Pelatih");
        System.out.print("Pilih jenis anggota (1/2): ");
        String pilihan = input.nextLine();

        if (pilihan.equals("1")) {
            hapusPemain();
        } else if (pilihan.equals("2")) {
            hapusPelatih();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public void hapusPemain() {
        try {
            System.out.print("Masukkan ID Pemain: ");
            int id = Integer.parseInt(input.nextLine());
            Pemain p = cariPemainById(id);
            if (p == null) {
                System.out.println("Pemain tidak ditemukan.");
                return;
            }
            pemainList.remove(p);
            System.out.println("Pemain berhasil dihapus.");
        } catch (NumberFormatException e) {
            System.out.println("ID harus berupa angka!");
        }
    }

    public void hapusPelatih() {
        try {
            System.out.print("Masukkan ID Pelatih: ");
            int id = Integer.parseInt(input.nextLine());
            Pelatih c = cariPelatihById(id);
            if (c == null) {
                System.out.println("Pelatih tidak ditemukan.");
                return;
            }
            pelatihList.remove(c);
            System.out.println("Pelatih berhasil dihapus.");
        } catch (NumberFormatException e) {
            System.out.println("ID harus berupa angka!");
        }
    }

    // ============== CARI DATA ==============
    public void cari() {
        System.out.println("Cari Data:");
        System.out.println("1. Pemain");
        System.out.println("2. Pelatih");
        System.out.print("Pilih jenis anggota (1/2): ");
        String pilihan = input.nextLine();

        if (pilihan.equals("1")) {
            cariPemain();
        } else if (pilihan.equals("2")) {
            cariPelatih();
        } else {
            System.out.println("Pilihan tidak valid.");
        }
    }

    public void cariPemain() {
        try {
            System.out.print("Masukkan ID Pemain: ");
            int id = Integer.parseInt(input.nextLine());
            Pemain p = cariPemainById(id);
            if (p == null) {
                System.out.println("Pemain tidak ditemukan.");
            } else {
                System.out.println("Data ditemukan: " + p.tampilInfo());
            }
        } catch (NumberFormatException e) {
            System.out.println("ID harus berupa angka!");
        }
    }

    public void cariPelatih() {
        try {
            System.out.print("Masukkan ID Pelatih: ");
            int id = Integer.parseInt(input.nextLine());
            Pelatih c = cariPelatihById(id);
            if (c == null) {
                System.out.println("Pelatih tidak ditemukan.");
            } else {
                System.out.println("Data ditemukan: " + c.tampilInfo());
            }
        } catch (NumberFormatException e) {
            System.out.println("ID harus berupa angka!");
        }
    }

    // ============== UTIL (Cari by ID) ==============
    public Pemain cariPemainById(int id) {
        for (Pemain p : pemainList) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    public Pelatih cariPelatihById(int id) {
        for (Pelatih c : pelatihList) {
            if (c.getId() == id) return c;
        }
        return null;
    }
}
