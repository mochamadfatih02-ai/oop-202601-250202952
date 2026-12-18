package id.ac.upb.asetpinjam.dao;

import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.function.Supplier;


/**
 * Minggu 11. Aturan sama dengan JdbcAsetDAO. Aset dimuat lewat AsetDAO yang diberikan,
 * peminjam dari tabel peminjam (join atau query terpisah, keputusan Anda).
 */
public class JdbcPeminjamanDAO implements PeminjamanDAO {

    private final Supplier<Connection> sumberKoneksi;
    private final AsetDAO asetDao;

    public JdbcPeminjamanDAO(Supplier<Connection> sumberKoneksi, AsetDAO asetDao) {
        this.sumberKoneksi = sumberKoneksi;
        this.asetDao = asetDao;
    }

    @Override
    public void simpan(Peminjaman p) {
        String sqlPeminjam = "INSERT INTO peminjam (id, nama) VALUES (?, ?) ON CONFLICT (id) DO NOTHING";
        String sqlPeminjaman =
                "INSERT INTO peminjaman (id, peminjam_id, aset_kode, mulai, selesai, status) "
                        + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection c = sumberKoneksi.get()) {
            c.setAutoCommit(false);
            try (PreparedStatement ps1 = c.prepareStatement(sqlPeminjam);
                 PreparedStatement ps2 = c.prepareStatement(sqlPeminjaman)) {
                ps1.setString(1, p.getPeminjam().id());
                ps1.setString(2, p.getPeminjam().nama());
                ps1.executeUpdate();

                ps2.setString(1, p.getId());
                ps2.setString(2, p.getPeminjam().id());
                ps2.setString(3, p.getAset().getKode());
                ps2.setTimestamp(4, Timestamp.valueOf(p.getMulai()));
                ps2.setTimestamp(5, Timestamp.valueOf(p.getSelesai()));
                ps2.setString(6, p.getStatus().name());
                ps2.executeUpdate();

                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menyimpan peminjaman " + p.getId(), e);
        }
    }

    @Override
    public Optional<Peminjaman> cariById(String id) {
        String sql = "SELECT p.peminjam_id, pm.nama, p.aset_kode, p.mulai, p.selesai, p.status "
                + "FROM peminjaman p JOIN peminjam pm ON pm.id = p.peminjam_id "
                + "WHERE p.id = ?";
        String peminjamId, namaPeminjam, asetKode, status;
        LocalDateTime mulai, selesai;
        try (Connection c = sumberKoneksi.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return Optional.empty();
                }
                peminjamId = rs.getString("peminjam_id");
                namaPeminjam = rs.getString("nama");
                asetKode = rs.getString("aset_kode");
                mulai = rs.getTimestamp("mulai").toLocalDateTime();
                selesai = rs.getTimestamp("selesai").toLocalDateTime();
                status = rs.getString("status");
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari peminjaman " + id, e);
        }

        Aset aset = asetDao.cariByKode(asetKode).orElseThrow(
                () -> new DataAksesException("Aset " + asetKode + " untuk peminjaman " + id + " tidak ditemukan", null));
        Peminjaman hasil = new Peminjaman(id, new Peminjam(peminjamId, namaPeminjam), aset, mulai, selesai);
        hasil.setStatusDariPenyimpanan(StatusPeminjaman.valueOf(status));
        return Optional.of(hasil);
    }

    @Override
    public boolean perbaruiStatus(String id, StatusPeminjaman status) {
        String sql = "UPDATE peminjaman SET status = ? WHERE id = ?";
        try (Connection c = sumberKoneksi.get(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, status.name());
            ps.setString(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal memperbarui status peminjaman " + id, e);
        }
    }
}
