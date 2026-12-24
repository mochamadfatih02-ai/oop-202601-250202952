package id.ac.upb.asetpinjam.api.aset;

import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.Aset;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;

/**
 * Minggu 12: logika aplikasi di antara controller dan repository.
 * Gunakan AsetFactory dari modul core untuk membuat objek aset (jangan membuat sendiri per jenis di sini).
 */
@Service
public class AsetService {

    private final AsetRepository repository;

    public AsetService(AsetRepository repository) {
        this.repository = repository;
    }

    /**
     * Minggu 12: buat aset dari permintaan lalu simpan.
     * Minggu 13: kode yang sudah ada melempar AsetSudahAdaException.
     */
    public AsetResponse buat(AsetRequest permintaan) {
        Aset aset = AsetFactory.buat(
                permintaan.jenis(), permintaan.kode(), permintaan.nama(), atribut(permintaan));
        repository.simpan(aset);
        return AsetResponse.dari(aset);
    }

    /** Minggu 12: tidak ketemu melempar AsetTidakDitemukanException. */
    public AsetResponse cari(String kode) {
        return repository.cariByKode(kode)
                .map(AsetResponse::dari)
                .orElseThrow(() -> new AsetTidakDitemukanException(kode));
    }

    /** Minggu 12. */
    public List<AsetResponse> semua() {
        return repository.semua().stream().map(AsetResponse::dari).toList();
    }

    /** Minggu 12: tidak ketemu melempar AsetTidakDitemukanException. */
    public void hapus(String kode) {
        if (!repository.hapus(kode)) {
            throw new AsetTidakDitemukanException(kode);
        }
    }

    // Memilih atribut sesuai jenis, urutannya mengikuti AsetFactory
    private String[] atribut(AsetRequest p) {
        if (p.jenis() == null) {
            return new String[0]; // AsetFactory yang akan menolak
        }
        return switch (p.jenis()) {
            case RUANG -> new String[] {Objects.toString(p.kapasitas(), null)};
            case LAPTOP -> new String[] {p.spesifikasi(), p.nomorInventaris()};
            case ALAT_LAB -> new String[] {p.laboratorium(), p.tingkatRisiko()};
            default -> new String[0];
        };
    }
}

