# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan
Saya melengkapi tiga exception domain (`PeminjamanBentrokException`, `KuotaHabisException`, `StatusTidakSahException`) dengan pesan yang jelas, membuat `Peminjaman.ubahStatus` yang hanya mengizinkan perpindahan status sesuai aturan

## Keputusan desain
- Pemeriksaan dilakukan sebelum perubahan keadaan, sehingga status dan jadwal tetap utuh apabila exception dilempar.
- Perpindahan status diatur melalui tabel `EnumMap` berisi `EnumSet`. Status akhir tidak memiliki entri sehingga tidak dapat berpindah lagi.
- Status DIAJUKAN tidak dihitung dalam kuota karena belum memegang aset. Kuota hanya menghitung DISETUJUI dan DIPINJAM.
- Status DITOLAK dan DIBATALKAN tidak menempati jadwal karena merupakan status akhir. Pemeriksaan ini dilakukan oleh `bentrokAktif`, sedangkan `bentrok()` minggu 7 tidak diubah.
- Kuota hanya berlaku untuk laptop, dikenali melalui `getJenis() == JenisAset.LAPTOP`.
- Alasan lengkap tercantum dalam `docs/asumsi.md`.

## Kendala
- Tabel perpindahan status awalnya keliru (memakai `DITERIMA` dan belum memuat DIPINJAM serta TERLAMBAT). Saya mencocokkannya dengan `docs/aturan-bisnis.md`.
- Terjadi error "cannot find symbol" karena konstruktor exception belum memiliki parameter. Saya menambahkan parameter yang diperlukan.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: `StatusTidakSahException`, `PeminjamanBentrokException`, `KuotaHabisException`, `Peminjaman.ubahStatus`, `JadwalPeminjaman.ajukan`, serta penjelasan konsep dan perbaikan error kompilasi.
- Prompt utama:
    - bertindaklah sebagai dosen dan jelaskan konsep minggu ke 9 ini dengan bahasa yang sederhana.
    - ada eror (saya menempelkan output erornya).
- Yang saya ubah atau tolak dari saran AI, dan alasannya: perubahan yang saya lakukan tidak banyak
- Satu hal yang saya pahami lebih baik sekarang: Jika suatu operasi gagal, objek harus tetap sama seperti sebelum operasi dicoba.

## Dukumentasi
![alt text](Assets/minggu9.1.png)
![alt text](Assets/minggu9.2.png)