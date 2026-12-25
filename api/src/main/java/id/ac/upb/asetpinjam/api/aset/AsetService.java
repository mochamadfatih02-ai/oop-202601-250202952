package id.ac.upb.asetpinjam.api.aset;

import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.Aset;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;

/** Minggu 12. Logika aplikasi di antara controller dan repository. */
@Service
public class AsetService {

    private final AsetRepository repository;

    public AsetService(AsetRepository repository) {
        this.repository = repository;
    }

    /** Buat aset lalu simpan. Kode ganda melempar AsetSudahAdaException. */
    public AsetResponse buat(AsetRequest permintaan) {
        Aset aset = AsetFactory.buat(
                permintaan.jenis(), permintaan.kode(), permintaan.nama(), atribut(permintaan));
        if (repository.cariByKode(aset.getKode()).isPresent()) {
            throw new AsetSudahAdaException(aset.getKode());
        }
        repository.simpan(aset);
        return AsetResponse.dari(aset);
    }

    /** Tidak ketemu melempar AsetTidakDitemukanException. */
    public AsetResponse cari(String kode) {
        return repository.cariByKode(kode)
                .map(AsetResponse::dari)
                .orElseThrow(() -> new AsetTidakDitemukanException(kode));
    }

    public List<AsetResponse> semua() {
        return repository.semua().stream().map(AsetResponse::dari).toList();
    }

    /** Tidak ketemu melempar AsetTidakDitemukanException. */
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

