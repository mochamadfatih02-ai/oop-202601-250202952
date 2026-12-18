# Catatan Minggu 11: Persistensi Data: DAO dan JDBC

## Yang saya kerjakan
Saya membuat JdbcAsetDAO dan JdbcPeminjamanDAO untuk mengakses PostgreSQL lewat JDBC. Semua SQL memakai PreparedStatement dan try-with-resources, SQLException dibungkus DataAksesException, dan objek aset dibuat lewat AsetFactory. Database dijalankan dengan docker compose up -d, lalu Minggu11DaoTest dijalankan dengan DB_URL, DB_USER, DB_PASSWORD yang diatur di terminal.

## Keputusan desain
- Hierarki aset dipetakan ke satu tabel aset dengan kolom jenis. Kolom khusus tiap jenis dibiarkan NULL untuk jenis lain. Skema dari dosen tidak diubah jadi tidak ada tambahan di docs/asumsi.md.
- Kode ganda tidak dicek manual, karena kunci utama kode membuat INSERT gagal lalu dibungkus DataAksesException.
- simpan peminjaman memakai transaksi dan menambah peminjam dengan ON CONFLICT DO NOTHING.

## Kendala
- Saat memahami cara menjalankan dan menghubungkan database.
- Saat mengatur variabel lingkungan di PowerShell, perintah `DB_URL=jdbc:postgresql://localhost:5432/asetpinjam` gagal dengan error `CommandNotFoundException`, karena itu sintaks Bash. Saya mengatasinya dengan memakai `$env:DB_URL = "..."`. Saya juga sempat salah paham bahwa perintah diketik di terminal pada folder proyek, bukan di dalam file.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: JdbcAsetDAO , JdbcPeminjamanDAO , penjelasan konsep DAO dan JDBC, serta cara menjalankan Docker dan mengatur variabel lingkungan di PowerShell.
- Prompt utama: 
    - jelaskan konsep minggu ke 11 ini dengan bahasa yang sederhana dan jelaskan juga apa itu DAO  dan JDBC
    - Bagaimana cara untuk memperbaiki eror ini (saya menempelkan erornya)
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak banyak yang saya ubah
- Satu hal yang saya pahami lebih baik sekarang: Dalam fungsi DAO Semua urusan database dikumpulkan di satu kelas khusus, jadi Kalau suatu hari database diganti, hanya kelas DAO yang perlu diubah.

## Dokumentasi
![alt text](Assets/minggu11.1.png)
![alt text](Assets/minggu11.2.png)
![alt text](Assets/minggu11.3.png)