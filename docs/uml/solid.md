# Prinsip SOLID pada AsetPinjam

## 1. Open/Closed Principle (OCP): Aset, Ruang, Laptop, AlatLab

`Aset` memiliki method abstract `hitungDenda()`, dan tiap subclass menulis hitungannya sendiri: `Ruang` 1 kali, `Laptop` 2 kali, `AlatLab` 4 kali denda dasar. Jika nanti ada jenis aset baru , cukup menambah kelas baru yang `extends Aset`. `Peminjaman` dan `KatalogAset` tidak perlu diubah, jadi kode terbuka untuk ditambah tetapi tertutup untuk diubah.

## 2. Liskov Substitution Principle (LSP): Aset, Ruang, Laptop, AlatLab

`Ruang`, `Laptop`, dan `AlatLab` mewarisi `Aset` dan bisa dipakai di mana pun tipe `Aset` diminta. `Peminjaman` menyimpan field `aset: Aset`, dan `KatalogAset` menyimpan semuanya dalam satu `List<Aset>` tanpa peduli jenisnya. Ketiganya memakai `dendaDasar()`, jadi hari negatif tetap ditolak, dan tidak ada yang mengubah `bisaDipinjam()`.