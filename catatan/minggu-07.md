# Catatan Minggu 07: Koleksi

## Yang saya kerjakan
- Saya mengisi empat method di JadwalPeminjaman.java: bentrok, semuaUrutMulai, perAset, dan hapus. Saya juga mengisi tes batas waktu di BatasBentrokTest.java.

## Keputusan desain
- Batas Waktu : Jika satu peminjaman selesai jam 10:00 dan peminjaman lain mulai jam 10:00 pada aset yang sama, saya anggap tidak bentrok, karena aset sudah bebas begitu peminjaman pertama selesai. Alasan lengkapnya ada di docs/asumsi.md.

- Struktur Data : Untuk data utama saya memakai List saja karena sederhana dan datanya sedikit. Map hanya dipakai untuk hasil perAset.

## Kendala
- Aset tidak punya getKodeAset(), yang benar getAset().getKode(). Saya memperbaikinya setelah membaca class Aset dan Peminjaman.
- Kompilasi gagal karena import Comparator dan HashMap belum ditulis. Saya menambahkannya.
- Tes juga sempat gagal karena import belum lengkap. Saya melengkapinya.
## Penggunaan AI
- Alat yang dipakai: claude
- Bagian yang dibantu AI: 
    - penjelasan konsep
    - kerangka tes batas dan
    - membaca pesan error.
- Prompt utama: 
    - jelaskan konsep minggu ke 7 ini menggunakan bahasa yang sederhana
    - Menempelkan pesan error dan meminta bantuan memperbaikinya
- Yang saya ubah atau tolak dari saran AI, dan alasannya:saran awal AI memakai getKodeAset() yang ternyata tidak ada, jadi saya ganti.
- Satu hal yang saya pahami lebih baik sekarang: `isBefore` bernilai false jika dua waktu sama persis, sehingga jadwal yang bersentuhan (misalnya selesai dan mulai pukul 11:00) tidak dianggap bentrok. Jika ingin dianggap bentrok, gunakan `!isAfter`.

## Dokumentasi
![alt text](Assets/minggu7.1.png)
![alt text](Assets/minggu7.2.png)