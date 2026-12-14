package id.ac.upb.asetpinjam.jadwal;

import id.ac.upb.asetpinjam.model.Peminjaman;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import id.ac.upb.asetpinjam.exception.KuotaHabisException;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;

/**
 * Jadwal peminjaman di memori.
 *
 * <p>Minggu 7: bentrok, semuaUrutMulai, perAset, hapus. Minggu 9: ajukan (melempar exception).
 * tambah() DISEDIAKAN dan sengaja TIDAK memeriksa apa pun.
 */
public class JadwalPeminjaman {

    private final List<Peminjaman> daftar = new ArrayList<>();
    private final int kuotaLaptop;

    public JadwalPeminjaman(int kuotaLaptop) {
        this.kuotaLaptop = kuotaLaptop;
    }

    protected int kuotaLaptop() {
        return kuotaLaptop;
    }

    protected List<Peminjaman> daftarMutable() {
        return daftar;
    }

    /** Menambah apa adanya tanpa pemeriksaan. */
    public void tambah(Peminjaman p) {
        daftar.add(p);
    }

    /**
     * Minggu 7: true jika {@code baru} bentrok dengan peminjaman yang sudah ada untuk ASET YANG SAMA.
     * Definisi "bentrok" di batas waktu (selesai sama dengan mulai) adalah KEPUTUSAN ANDA (docs/asumsi.md).
     */
    public boolean bentrok(Peminjaman baru) {
        for (Peminjaman p : daftar) {
            boolean asetSama = p.getAset().getKode().equals(baru.getAset().getKode());
            boolean tumpangTindih =
                    baru.getMulai().isBefore(p.getSelesai())
                    && p.getMulai().isBefore(baru.getSelesai());
            if (asetSama && tumpangTindih) {
                return true;
            }
        }
        return false;
    }

    /** Minggu 7: semua peminjaman, diurutkan menurut waktu mulai (gunakan Comparator). */
    public List<Peminjaman> semuaUrutMulai() {
        List<Peminjaman> salinan = new ArrayList<>(daftar);
        salinan.sort(Comparator.comparing(Peminjaman::getMulai));
        return salinan;
    }

    /** Minggu 7: peminjaman dikelompokkan menurut kode aset. */
    public Map<String, List<Peminjaman>> perAset() {
        Map<String, List<Peminjaman>> hasil = new HashMap<>();
        for (Peminjaman p : daftar) {
            hasil.computeIfAbsent(p.getAset().getKode(), k -> new ArrayList<>()).add(p);
        }
        return hasil;
    }

    /** Minggu 7: hapus peminjaman berdasarkan id. True jika ada yang terhapus. */
    public boolean hapus(String id) {
        return daftar.removeIf(p -> p.getId().equals(id));
    }

    /**
     * minggu 9
     */
public void ajukan(Peminjaman baru) {
    if (bentrokAktif(baru)) {
        throw new PeminjamanBentrokException(baru.getAset().getKode());
    }

    if (adalahLaptop(baru)) {
        String idPeminjam = baru.getPeminjam().id();
        int aktif = 0;
        for (Peminjaman p : daftar) {
            boolean milikSama = p.getPeminjam().id().equals(idPeminjam);
            boolean statusAktif = p.getStatus() == StatusPeminjaman.DISETUJUI
                               || p.getStatus() == StatusPeminjaman.DIPINJAM;
            if (milikSama && statusAktif && adalahLaptop(p)) {
                aktif++;
            }
        }
        if (aktif >= kuotaLaptop) {
            throw new KuotaHabisException(idPeminjam, kuotaLaptop);
        }
    }

    daftar.add(baru);
}

private boolean adalahLaptop(Peminjaman p) {
    return p.getAset().getJenis() == JenisAset.LAPTOP;
}

private boolean bentrokAktif(Peminjaman baru) {
    for (Peminjaman p : daftar) {
        if (p.getStatus() == StatusPeminjaman.DITOLAK
                || p.getStatus() == StatusPeminjaman.DIBATALKAN) {
            continue;
        }
        boolean asetSama = p.getAset().getKode().equals(baru.getAset().getKode());
        boolean tumpangTindih = baru.getMulai().isBefore(p.getSelesai())
                             && p.getMulai().isBefore(baru.getSelesai());
        if (asetSama && tumpangTindih) {
            return true;
        }
    }
    return false;
    }
}
