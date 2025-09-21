# Postest-PBO-3

# 🏀Sistem Basis Data Eskul Basket🏀
*Dimas Aji Mukti 2409116107*

Konsep OOP (Object Oriented Progrmming) yang diterapkan :
1. **Encapsulation**  
  - Atribut di setiap class diset sebagai private agar tidak bisa diakses langsung dari luar.
  - Data hanya bisa diakses atau diubah melalui getter dan setter.

2. **Inheritance**  
  - Superclass: Anggota (menyimpan data umum seperti id, nama, kelas).
  - Subclass:
    Pemain → menambahkan atribut khusus posisi.
    Pelatih → menambahkan atribut khusus spesialisasi.

    Dengan inheritance, kode lebih efisien karena atribut umum tidak perlu ditulis ulang di subclass.

3. **Polymorphism & Overriding**  
  - Method tampilInfo() di Anggota diturunkan ke subclass.
  - Namun, setiap subclass melakukan overriding agar menampilkan data sesuai kebutuhan:
      Pemain → menampilkan id, nama, kelas, posisi.
      Pelatih → menampilkan id, nama, spesialisasi.

📂 Struktur Proyek
  📋 Fitur Program
  
    1. Tambah Pemain
    2. Lihat Daftar Pemain
    3. Tambah Pelatih
    4. Lihat Daftar Pelatih
    5. Ubah Data Anggota
    6. Hapus Anggota
    7. Cari Anggota
    8. Keluar

Cari Anggota

Keluar
