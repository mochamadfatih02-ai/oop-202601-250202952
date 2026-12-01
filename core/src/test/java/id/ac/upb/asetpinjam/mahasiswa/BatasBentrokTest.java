package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;

import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;


/**
 * FOLDER INI MILIK ANDA. Tulis tes Anda sendiri di sini (minggu 7 dan seterusnya).
 *
 * <p>Tes dosen sengaja tidak menentukan: apakah peminjaman 09:00-11:00 dan 11:00-13:00 pada aset yang sama
 * bentrok? Putuskan, catat alasannya di docs/asumsi.md, lalu tuliskan tesnya di sini.
 * Hapus @Disabled setelah Anda mengisinya.
 *
 * <p>Syarat minggu 10: folder ini memuat minimal 8 tes (tidak termasuk contoh bawaan ini).
 */
class BatasBentrokTest {

    @Test
    void selesaiSamaDenganMulai() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        Peminjam peminjam = new Peminjam("P01", "Budi");
        Aset proyektor = new Aset("PRJ-01", "Proyektor") {
            @Override
            public long hitungDenda(int hariTerlambat) {
                return 0;
            }
        };

        LocalDateTime delapan = LocalDateTime.of(2026, 12, 1, 8, 0);
        LocalDateTime sepuluh = LocalDateTime.of(2026, 12, 1, 10, 0);
        LocalDateTime duaBelas = LocalDateTime.of(2026, 12, 1, 12, 0);

        jadwal.tambah(new Peminjaman("A", peminjam, proyektor, delapan, sepuluh));
        Peminjaman baru = new Peminjaman("B", peminjam, proyektor, sepuluh, duaBelas);

        assertThat(jadwal.bentrok(baru)).isFalse();
    }
}


