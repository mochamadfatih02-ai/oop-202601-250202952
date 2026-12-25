package id.ac.upb.asetpinjam.api.aset;

import id.ac.upb.asetpinjam.model.JenisAset;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Badan permintaan untuk membuat aset. Atribut yang dipakai bergantung pada jenis:
 * RUANG: kapasitas; LAPTOP: spesifikasi, nomorInventaris; ALAT_LAB: laboratorium, tingkatRisiko.
 *
 * <p>Minggu 13: tambahkan anotasi validasi Jakarta (@NotBlank, @NotNull, dan seterusnya) pada komponen record.
 */
public record AsetRequest(
        @NotNull(message = "jenis wajib diisi") JenisAset jenis,
        @NotBlank(message = "kode wajib diisi") String kode,
        @NotBlank(message = "nama wajib diisi") String nama,
        Integer kapasitas,
        String spesifikasi,
        String nomorInventaris,
        String laboratorium,
        String tingkatRisiko) {

    @AssertTrue(message = "kapasitas wajib diisi untuk RUANG")
    public boolean isKapasitasLengkap() {
        return jenis != JenisAset.RUANG || kapasitas != null;
    }

    @AssertTrue(message = "spesifikasi dan nomorInventaris wajib diisi untuk LAPTOP")
    public boolean isDataLaptopLengkap() {
        return jenis != JenisAset.LAPTOP || (terisi(spesifikasi) && terisi(nomorInventaris));
    }

    @AssertTrue(message = "laboratorium dan tingkatRisiko wajib diisi untuk ALAT_LAB")
    public boolean isDataAlatLabLengkap() {
        return jenis != JenisAset.ALAT_LAB || (terisi(laboratorium) && terisi(tingkatRisiko));
    }

    private static boolean terisi(String s) {
        return s != null && !s.isBlank();
    }
}
