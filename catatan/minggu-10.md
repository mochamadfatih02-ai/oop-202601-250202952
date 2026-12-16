# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
Saya mengisi `AsetFactory.buat` untuk membuat aset Ruang, Laptop, dan Alat Lab, dengan masukan tidak valid ditolak lewat `IllegalArgumentException`. Saya juga mengisi `LayananDenda` agar menerima `AturanDenda` lewat konstruktor dan menolak nilai null. Terakhir, saya menulis 10 tes buatan sendiri di file `TesBuatanSaya.java` pada folder `mahasiswa/`.

## Keputusan desain
- Pembuatan aset dikumpulkan di `AsetFactory.buat`, dan data yang salah ditolak sejak awal dengan `IllegalArgumentException` agar objek rusak tidak terbentuk. 
- `LayananDenda` memakai `AturanDenda` yang disuntikkan lewat konstruktor, sehingga aturan denda (misalnya `DendaFlat` atau `DendaProgresif`) dapat diganti tanpa mengubah kelasnya. 
- Tes saya mencakup keputusan A-01 di `docs/asumsi.md` (peminjaman yang hanya bersentuhan di batas waktu tidak bentrok), serta factory, strategy, dan denda progresif, tanpa angka rupiah tetap karena denda bergantung pada `Varian`. 
- Tes yang paling penting menurut saya adalah tes batas bentrok (`mulaiSamaDenganSelesaiTidakBentrok` dan `BatasBentrokTest.selesaiSamaDenganMulai`), karena jika salah, peminjam bisa ditolak padahal aset bebas, atau dua orang memakai aset yang sama bersamaan. Tes validasi factory berikutnya, karena data rusak dapat menyebar ke bagian lain.

## Kendala
Kendala saya ada pada saat membuat tes. Tes dosen sudah mencakup banyak skenario factory dan strategy, sehingga sebagian tes saya menguji skenario serupa dengan data dan penulisan sendiri sendiri, sedangkan tes batas bentrok dan denda progresif itu menambah cakupan baru.

## Penggunaan AI
- Alat yang dipakai: claude
- Bagian yang dibantu AI: 
    - `AsetFactory.buat`
    - `LayananDenda`
    - penjelasan konsep.
- Prompt utama: 
    - jelaskan konsep minggu ke 10 ini dan gunakan bahasa yang sederhana saja
    - jelaskan apa itu factory dan strategy dan bagaimana cara penerapanya
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya membuat file tes terpisah agar `BatasBentrokTest.java` bawaan dosen tidak berubah. 
- Satu hal yang saya pahami lebih baik sekarang: Strategy membuat aturan dapat diganti tanpa mengubah kelas utama, dan kasus batas penting dites.

## Dokumentasi
![alt text](Assets/minggu10.1.png)
![alt text](Assets/minggu10.2.png)
