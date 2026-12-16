package id.ac.upb.asetpinjam.factory;

import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

/** Minggu 10: pola Factory. Satu pintu untuk membuat aset dari jenisnya. */
public final class AsetFactory {

    private AsetFactory() {
    }


    public static Aset buat(JenisAset jenis, String kode, String nama, String... atribut) {
        if (jenis == null) {
            throw new IllegalArgumentException("Jenis aset tidak boleh null");
        }
        if (atribut == null) {
            throw new IllegalArgumentException("Atribut tidak boleh null");
        }
        switch (jenis) {
            case RUANG:
                cekJumlah(atribut, 1);
                return new Ruang(kode, nama, ubahKeAngka(atribut[0]));
            case LAPTOP:
                cekJumlah(atribut, 2);
                return new Laptop(kode, nama, atribut[0], atribut[1]);
            case ALAT_LAB:
                cekJumlah(atribut, 2);
                return new AlatLab(kode, nama, atribut[0], ubahKeRisiko(atribut[1]));
            default:
                throw new IllegalArgumentException("Jenis aset tidak dikenal: " + jenis);
        }
    }

    private static void cekJumlah(String[] atribut, int diharapkan) {
        if (atribut.length != diharapkan) {
            throw new IllegalArgumentException(
                    "Jumlah atribut harus " + diharapkan + ", tetapi " + atribut.length);
        }
    }

    private static int ubahKeAngka(String teks) {
        try {
            return Integer.parseInt(teks.trim());
        } catch (NumberFormatException | NullPointerException e) {
            throw new IllegalArgumentException("Angka tidak valid: " + teks);
        }
    }

    private static TingkatRisiko ubahKeRisiko(String teks) {
        try {
            return TingkatRisiko.valueOf(teks.trim().toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new IllegalArgumentException("Tingkat risiko tidak valid: " + teks);
        }
    }
}
