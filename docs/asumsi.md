# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

Salin setiap pertanyaan ambigu (nomor 1 sampai 7) ke sini dan jawab. Contoh:

## A-01: batas waktu bentrok (minggu 7)
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: Tidak bentrok.
- Alasan: Peminjaman pertama selesai tepat pukul 11:00, jadi aset sudah bebas saat peminjaman kedua mulai. Rentang waktu saya anggap mulai dari batas awal sampai sebelum batas akhir. Ini juga cocok dengan kebiasaan jadwal ruang kelas, yang boleh berurutan tanpa jeda.
- Dampak ke kode: Method `bentrok` di `JadwalPeminjaman` memakai perbandingan tegas (`isBefore`): bentrok hanya jika `mulaiBaru < selesaiLama` dan `mulaiLama < selesaiBaru`. Kalau memakai `<=`, waktu yang hanya bersentuhan akan dianggap bentrok.
- Tes yang membuktikan: `BatasBentrokTest.selesaiSamaDenganMulai`, yang membuat dua peminjaman pada aset yang sama (08:00-10:00 lalu 10:00-12:00) dan menyatakan hasilnya tidak bentrok.

## A-02: Exception Handling (minggu 9)
- Pertanyaan 1:
  Apakah DIAJUKAN dihitung dalam kuota laptop?
- Keputusan: Tidak. Kuota hanya menghitung peminjaman berstatus DISETUJUI atau DIPINJAM milik     peminjam yang sama.
- Alasan: Aturan pasti pada `aturan-bisnis.md` menyebut kuota dihitung dari laptop yang aktif (DISETUJUI atau DIPINJAM). Pengajuan yang belum disetujui belum memegang aset, sehingga belum layak mengurangi kuota.
- Konsekuensi: Peminjam dapat mengajukan beberapa laptop sekaligus. Namun, pembatasan tetap berlaku karena kuota diperiksa terhadap peminjaman yang sudah aktif.

- Pertanyaan 2:
  Apakah DITOLAK dan DIBATALKAN masih menempati jadwal?
- Keputusan: Tidak. Peminjaman berstatus DITOLAK atau DIBATALKAN diabaikan saat memeriksa bentrok pada `ajukan`.
- Alasan: Kedua status tersebut adalah status akhir, sehingga aset tidak jadi dipakai. Jika tetap dianggap menempati jadwal, aset akan terblokir tanpa alasan dan peminjam lain tidak dapat memakainya.
- Catatan penerapan: Pemeriksaan ini dilakukan oleh `bentrokAktif` di dalam `ajukan`. Method `bentrok()` dari minggu 7 tidak diubah agar perilaku dan tes minggu 7 tetap sama.

### Tes yang membuktikan keputusan (minggu 9)
- Peminjaman DITOLAK tidak menyebabkan `ajukan` bentrok pada waktu yang sama.
- Peminjaman DIBATALKAN tidak menyebabkan `ajukan` bentrok pada waktu yang sama.
- Peminjaman DIAJUKAN tidak mengurangi kuota laptop.
- Setelah `ajukan` gagal karena bentrok atau kuota, jumlah peminjaman di jadwal tidak berubah.


## Asumsi lain

- Rumus denda progresif :
  flat + (flat × hariTerlambat / 15)

  Alasan :
  Setiap 15 hari keterlambatan menambah satu kali denda flat, sehingga
  keterlambatan yang lebih lama dikenai denda yang makin berat.

