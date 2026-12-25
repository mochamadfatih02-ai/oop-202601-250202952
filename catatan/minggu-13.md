# Catatan Minggu 13: REST API Lanjutan dan Modern OOP

## Yang saya kerjakan
Saya menambahkan validasi input pada AsetRequest dan menyeragamkan penanganan error melalui GlobalExceptionHandler. Saya juga membuat laporan jumlah aset per jenis menggunakan stream, serta kelas generik Halaman<T> untuk membagi daftar aset per halaman.

## Keputusan desain
- Atribut umum (jenis, kode, nama) wajib diisi, diperiksa dengan @NotNull dan @NotBlank.
- Atribut khusus hanya wajib untuk jenisnya masing-masing, diperiksa dengan @AssertTrue.
- Kapasitas negatif diperiksa oleh aturan domain, sehingga respons berisi pesan.
- Kode ganda menghasilkan 409, sedangkan aset tidak ditemukan menghasilkan 404.
- Halaman<T> dibuat generik agar dapat dipakai ulang untuk berbagai jenis data dengan tipe yang tetap aman.

## Kendala
Kesulitan saya adalah menentukan validasi untuk atribut yang bergantung pada jenis aset, karena tidak semua jenis memerlukan atribut yang sama. Saya mengatasinya dengan memakai @AssertTrue agar pemeriksaan hanya berlaku untuk jenis yang sesuai.

## Penggunaan AI
- Alat yang dipakai: Claude
- Bagian yang dibantu AI: penjelasan konsep, kode AsetRequest, AsetController, AsetService, GlobalExceptionHandler, LaporanController, Halaman
- Prompt utama: 
    - jelaskan konsep minggu 13 ini menggunakan bahsa yang mudah dipahami
    - apakah wajib unutuk membuat `halaman.java`?apa fungsinya?
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Tidak banyak yang saya ubah karena sudah sesuai dengan hasil test nya
- Satu hal yang saya pahami lebih baik sekarang:Penanganan error yang dipusatkan di satu kelas membuat bentuk respons API seragam.

## Dokumentasi
![alt text](Assets/minggu13.1.png)
![alt text](Assets/minggu13.2.png)
![alt text](Assets/minggu13.3.png)