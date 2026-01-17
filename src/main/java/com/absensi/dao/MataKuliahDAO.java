package com.absensi.dao;

import com.absensi.model.MataKuliah;
import com.absensi.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MataKuliahDAO {

    public List<MataKuliah> getAll() {
        List<MataKuliah> list = new ArrayList<>();
        String sql = "SELECT * FROM matakuliah";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                MataKuliah mk = new MataKuliah(
                        rs.getInt("id"),
                        rs.getString("kode"),
                        rs.getString("nama")
                );
                list.add(mk);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
