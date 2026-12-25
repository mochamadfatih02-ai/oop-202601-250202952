package id.ac.upb.asetpinjam.api.aset;

import java.util.List;

/** Pembungkus generik hasil per halaman; bisa dipakai untuk daftar apa pun. */
public record Halaman<T>(List<T> isi, int nomor, int ukuran, int total) {

    public static <T> Halaman<T> dari(List<T> semua, int nomor, int ukuran) {
        if (nomor < 0 || ukuran < 1) {
            throw new IllegalArgumentException("Halaman atau ukuran tidak valid");
        }
        List<T> isi = semua.stream().skip((long) nomor * ukuran).limit(ukuran).toList();
        return new Halaman<>(isi, nomor, ukuran, semua.size());
    }
}