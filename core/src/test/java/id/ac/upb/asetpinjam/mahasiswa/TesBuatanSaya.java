package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.denda.DendaFlat;
import id.ac.upb.asetpinjam.denda.DendaProgresif;
import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.Ruang;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class TesBuatanSaya {

    private final Peminjam budi = new Peminjam("P1", "Budi");
    private final Aset aula = new Ruang("R-1", "Aula", 50);

    private LocalDateTime jam(int j) {
        return LocalDateTime.of(2026, 12, 15, j, 0);
    }

    private Peminjaman pinjam(String id, int mulai, int selesai) {
        return new Peminjaman(id, budi, aula, jam(mulai), jam(selesai));
    }

    // ===== Factory =====

    @Test
    void factoryBuatRuangValid() {
        Aset a = AsetFactory.buat(JenisAset.RUANG, "R1", "Aula", "50");
        assertThat(a.getJenis()).isEqualTo(JenisAset.RUANG);
        assertThat(((Ruang) a).getKapasitas()).isEqualTo(50);
    }

    @Test
    void factoryBuatLaptopValid() {
        Aset a = AsetFactory.buat(JenisAset.LAPTOP, "L1", "Laptop A", "i5 8GB", "INV-001");
        assertThat(a).isInstanceOf(Laptop.class);
    }

    @Test
    void factoryJenisNullDitolak() {
        assertThatThrownBy(() -> AsetFactory.buat(null, "X", "X", "1"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryJumlahAtributSalahDitolak() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.LAPTOP, "L1", "Laptop", "i5"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void factoryKapasitasBukanAngkaDitolak() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.RUANG, "R1", "Aula", "abc"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // ===== Strategy =====

    @Test
    void layananDendaStrategiNullDitolak() {
        assertThatThrownBy(() -> new LayananDenda(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void layananDendaMemakaiStrategiYangDisuntik() {
        LayananDenda layanan = new LayananDenda((aset, hari) -> hari * 1000L);
        assertThat(layanan.hitung(aula, 3)).isEqualTo(3000L);
    }

    // ===== Bentrok batas waktu (keputusan A-01) =====

    @Test
    void mulaiSamaDenganSelesaiTidakBentrok() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        jadwal.tambah(pinjam("A", 10, 12));
        assertThat(jadwal.bentrok(pinjam("B", 8, 10))).isFalse();
    }

    @Test
    void tumpangTindihSebagianBentrok() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        jadwal.tambah(pinjam("A", 8, 10));
        assertThat(jadwal.bentrok(pinjam("B", 9, 11))).isTrue();
    }

    // ===== Denda progresif =====

    @Test
    void dendaProgresifTidakPernahLebihMurahDariFlat() {
        for (int hari = 0; hari <= 60; hari++) {
            assertThat(new DendaProgresif().hitung(aula, hari))
                    .isGreaterThanOrEqualTo(new DendaFlat().hitung(aula, hari));
        }
    }
}
