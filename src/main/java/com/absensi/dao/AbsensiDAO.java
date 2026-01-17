package com.absensi.dao;

import com.absensi.model.Absensi;
import com.absensi.model.Mahasiswa;
import com.absensi.model.MataKuliah;
import com.absensi.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AbsensiDAO {

    public void insert(Absensi a) {
        String sql = """
            INSERT INTO absensi
            (mahasiswa_id, matakuliah_id, jam_masuk, jam_pulang, status)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, a.getMahasiswa().getId());
            ps.setInt(2, a.getMataKuliah().getId());
            ps.setTime(3, Time.valueOf(a.getJamMasuk()));
            ps.setTime(4, Time.valueOf(a.getJamPulang()));
            ps.setString(5, a.getStatus());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Absensi> getAll() {
        List<Absensi> list = new ArrayList<>();
        String sql = """
            SELECT a.id, a.jam_masuk, a.jam_pulang, a.status,
                   m.id AS m_id, m.nim, m.nama,
                   mk.id AS mk_id, mk.kode, mk.nama AS mk_nama
            FROM absensi a
            JOIN mahasiswa m ON a.mahasiswa_id = m.id
            JOIN matakuliah mk ON a.matakuliah_id = mk.id
        """;

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Mahasiswa m = new Mahasiswa(
                        rs.getInt("m_id"),
                        rs.getString("nim"),
                        rs.getString("nama")
                );

                MataKuliah mk = new MataKuliah(
                        rs.getInt("mk_id"),
                        rs.getString("kode"),
                        rs.getString("mk_nama")
                );

                Absensi a = new Absensi(
                        rs.getInt("id"),
                        m,
                        mk,
                        rs.getTime("jam_masuk").toLocalTime(),
                        rs.getTime("jam_pulang").toLocalTime(),
                        rs.getString("status")
                );

                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void update(Absensi a) {
        String sql = """
            UPDATE absensi
            SET mahasiswa_id=?, matakuliah_id=?, jam_masuk=?, jam_pulang=?, status=?
            WHERE id=?
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, a.getMahasiswa().getId());
            ps.setInt(2, a.getMataKuliah().getId());
            ps.setTime(3, Time.valueOf(a.getJamMasuk()));
            ps.setTime(4, Time.valueOf(a.getJamPulang()));
            ps.setString(5, a.getStatus());
            ps.setInt(6, a.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM absensi WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
