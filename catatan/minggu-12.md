# Catatan Minggu 12: REST API Dasar dengan Spring Boot

## Yang saya kerjakan
Saya mengisi `AsetService` dan `AsetController` untuk menambah, melihat, dan menghapus data aset melalui REST API. Controller menerima permintaan HTTP, service menjalankan logika, dan repository menyimpan data di memori. Saya menjalankan aplikasi dengan Maven dan mencobanya melalui Swagger UI.

## Keputusan desain
- AsetService memilih atribut sesuai jenis aset, lalu membuat objek melalui AsetFactory.
- Atribut yang kosong (null) tidak diberi nilai bawaan, tetapi diteruskan ke factory dan model untuk diperiksa.
- Aset yang tidak ditemukan dijawab dengan 404. Input yang ditolak dengan IllegalArgumentException dijawab dengan 400.

## Kendala
Saat menjalankan mvn -pl api spring-boot:run, muncul BUILD FAILURE karena modul asetpinjam-core tidak ditemukan. Solusinya adalah menjalankan mvn -pl api -am install -DskipTests, lalu menjalankan aplikasi kembali.

## Penggunaan AI
- Alat yang dipakai: (nama, atau "tidak memakai")
- Bagian yang dibantu AI: penjelasan konsep REST API, kode AsetService, kode AsetController dan penanganan error, cara menjalankan dan menguji aplikasi, penyelesaian error Maven.
- Prompt utama: 
    - jelaskan konsep minggu ke 12 dengan bahsa sederhana ,dan jelaskan apa itu REST API
    - terdapat eror saat menjalankan maven nya
- Yang saya ubah atau tolak dari saran AI, dan alasannya: tidak saya ubah karena sudah sesuai
- Satu hal yang saya pahami lebih baik sekarang: alur permintaan REST API dan pembagian tugas antara controller, service, dan repository.

## Dokumentasi
![alt text](Assets/minggu12.1.png)
![alt text](Assets/minggu12.2.png)
![alt text](Assets/minggu12.3.png)
![alt text](Assets/minggu12.4.png)