# Catatan Minggu 05: Abstraction

## Yang saya kerjakan
- `Aset` dijadikan `abstract class`; `bisaDipinjam()` diisi (true hanya jika statusTERSEDIA dan kondisi bukan RUSAK_BERAT); `hitungDenda` dijadikan method abstrak.
- Logika denda dasar dipindah dari `hitungDenda` ke method `protected dendaDasar` di `Aset`agar tidak ditulis ulang di tiap subclass.
- `Ruang`, `Laptop`, `AlatLab` meng-override `hitungDenda` dengan memanggil `dendaDasar`(pengali 1, 2, dan 4, sama seperti minggu 4).
- `DendaFlat` dan `DendaProgresif` mengimplementasikan interface `AturanDenda`.

## Keputusan desain
- Rumus denda progresif: `flat + (flat × hariTerlambat / 15)`, flat adalah `aset.hitungDenda(hariTerlambat)`. Flat tumbuh seiring lamanya keterlambatan, sehingga makin lama terlambat makin berat. Angka pembagi 15 saya pilih sendiri karena aturan tidak menentukannya (lihat `docs/asumsi.md`).
- `dendaDasar` dipertahankan di `Aset` (tidak ditulis ulang di tiap subclass) untuk menghindari duplikasi kode. Jika aturan denda dasar berubah, cukup diubah di satu tempat.
- Validasi hari negatif tidak diulang di `DendaFlat` dan `DendaProgresif` karena sudah ditangani `hitungDenda` lewat `dendaDasar`.

## Kendala
- Setelah `hitungDenda` di `Aset` dijadikan abstrak, pemanggilan `super.hitungDenda(...)` di `Ruang`, `Laptop`, dan `AlatLab` tidak bisa dipakai lagi. Saya mengatasinya dengan memindahkan logika dasar ke `dendaDasar` dan memanggilnya dari tiap subclass.
- Muncul error compile di `DendaProgresif` (`';' expected`) karena method `hitung` tertulis bersarang di dalam method `hitung`. Saya perbaiki dengan menyisakan satu method saja.
- Saya sempat bingung makna "tambah satu kali flat" pada rumus progresif. Setelah dihitung dengan contoh angka, saya paham bahwa flat bergantung pada jumlah hari terlambat, bukan angka tetap.


## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: 
    - Penjelasan konsep abstract class dan interface 
    - Pemeriksaan `Aset.bisaDipinjam()`, `Aset.hitungDenda`/`dendaDasar`.
    - Penelusuran error compile.
- Prompt utama: 
    - jelaskan konsep minggu ke 5 ini
    - Menempel output error dari `.\scripts\uji.ps1 05` untuk mencari penyebab build gagal
- Yang saya ubah atau tolak dari saran AI, dan alasannya:
    - AI awalnya mencontohkan rumus progresif dengan pembagi 30, saya memakai pembagi 15 agar tambahan denda terasa lebih mudah. Saya juga memilih mempertahankan `dendaDasar` setelah membandingkannya dengan cara lain (menulis ulang logika di tiap subclass) karena lebih rapi dan tidak duplikatif.
- Satu hal yang saya pahami lebih baik sekarang: Kapan memakai abstract class (berbagi state dan perilaku) dan kapan memakai interface (kontrak kemampuan).

## Dokumentasi
![alt text](Assets/minggu5.png)
![alt text](Assets/minggu5.1.png)