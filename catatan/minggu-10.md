# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
Saya mengisi `AsetFactory.buat` untuk membuat aset Ruang, Laptop, dan Alat Lab, dengan masukan tidak valid ditolak lewat `IllegalArgumentException`. Saya juga mengisi `LayananDenda` agar menerima `AturanDenda` lewat konstruktor dan menolak nilai null. Terakhir, saya menulis 10 tes buatan sendiri di file `TesBuatanSaya.java` pada folder `mahasiswa/`.

## Keputusan desain
- **Factory:** Semua pembuatan aset dikumpulkan di `AsetFactory.buat`. Data yang salah, yaitu jumlah atribut tidak sesuai, angka tidak valid, risiko tidak dikenal, dan jenis null, ditolak sejak awal dengan `IllegalArgumentException` agar objek yang rusak tidak terbentuk.
- **Strategy:** `LayananDenda` tidak menghitung denda sendiri, tetapi memakai `AturanDenda` yang disuntikkan lewat konstruktor. Dengan begitu aturan denda dapat diganti (misalnya `DendaFlat` atau `DendaProgresif`) tanpa mengubah `LayananDenda`.
- **Tes:** Tes saya mencakup keputusan A-01 pada `docs/asumsi.md`, yaitu peminjaman yang hanya bersentuhan di batas waktu tidak dianggap bentrok. Saya juga menulis tes untuk factory, strategy, dan denda progresif. Tes tidak memakai angka rupiah tetap, karena nilai denda per hari bergantung pada `Varian`; hasilnya dibandingkan dengan `hitungDenda`.
- **Tes yang paling penting:** Menurut saya tes batas bentrok (`mulaiSamaDenganSelesaiTidakBentrok`, bersama `BatasBentrokTest.selesaiSamaDenganMulai`) adalah yang terpenting. Jika keputusan ini salah, peminjam bisa ditolak padahal aset sebenarnya masih bebas, atau dua orang bisa memakai aset yang sama pada waktu yang sama. Tes validasi factory berada di urutan berikutnya, karena data yang rusak dapat menyebar ke bagian program lain.


## Kendala
(Apa yang sulit dan bagaimana Anda mengatasinya)

## Penggunaan AI
- Alat yang dipakai: (nama, atau "tidak memakai")
- Bagian yang dibantu AI: (kelas/metode)
- Prompt utama: (tempel 1-3 prompt yang paling menentukan)
- Yang saya ubah atau tolak dari saran AI, dan alasannya:
- Satu hal yang saya pahami lebih baik sekarang:
