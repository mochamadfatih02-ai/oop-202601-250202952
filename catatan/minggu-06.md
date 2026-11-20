# Catatan Minggu 06: UML dan SOLID

## Yang saya kerjakan
Pada minggu ini, saya mengerjakan dokumentasi UML dan prinsip SOLID pada program peminjaman aset.
Saya membuat Class Diagram dan Sequence Diagram di draw.io berdasarkan kode yang sudah ada. Berkasnya class_diagram.drawio dan sequence_peminjaman.drawio, masing-masing dengan gambar PNG-nya. Sequence Diagram menggambarkan pengajuan peminjaman lewat JadwalPeminjaman.ajukan() dengan skenario sukses dan bentrok (fragmen alt). Saya juga menulis solid.md yang menjelaskan dua prinsip SOLID, yaitu Open/Closed dan Liskov Substitution, pada hierarki Aset. Tidak ada perubahan kode, karena kedua prinsip itu sudah terlihat di kode.

## Keputusan desain
- Saya memilih OCP dan LSP karena keduanya paling jelas terlihat di kode: Aset punya hitungDenda() abstract yang ditulis sendiri oleh Ruang, Laptop, dan AlatLab, dan ketiganya bisa dipakai di mana pun tipe Aset diminta.
- Sequence Diagram mengikuti alur di komentar kode JadwalPeminjaman: ajukan() memanggil bentrok(), lalu tambah() bila tidak bentrok atau melempar exception bila bentrok.

## Kendala
Kendala utama saya adalah memahami cara membuat Class Diagram dan Sequence Diagram. Pada Class Diagram, saya mengalami kesulitan memahami tanda visibility (+, -, #), jenis relasi, dan multiplicity. Pada Sequence Diagram, saya mengalami kesulitan menentukan alur yang digambar karena bentrok() dan ajukan() masih berstatus TODO. Kendala tersebut saya atasi dengan mencatat isi setiap kelas, mencocokkannya dengan kode, dan mengikuti alur yang tertulis pada komentar kode JadwalPeminjaman.

## Penggunaan AI
- Alat yang dipakai: claude
- Bagian yang dibantu AI: Memahami uml, langkah-langkah membuat class diagram dan sequence diagram
- Prompt utama: 
    - bertindaklah sebagai seorang ahli dan jelaskan konsep minggu ke 6 ini
    - jelaskan pengertian dari clas diagram,sequence diagram dan prinsip solid beserta fungsinya 
- Yang saya ubah atau tolak dari saran AI, dan alasannya:Kelas LayananPeminjaman yang diusulkan AI saya tolak karena tidak ada di kode saya, dan solid.md saya kurangi menjadi dua prinsip agar lebih mudah saya pahami.
- Satu hal yang saya pahami lebih baik sekarang:Saya jadi lebih memahami Class Diagram dan Sequence Diagram, diagram harus mengikuti kode, bukan sebaliknya. serta penerapan prinsip SOLID .

## Dokumentasi
![alt text](Assets/minggu6.1.png)
![alt text](Assets/minggu6.2.png)
