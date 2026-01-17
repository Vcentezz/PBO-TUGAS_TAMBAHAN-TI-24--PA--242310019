package com.absensi.service;

import com.absensi.dao.AbsensiDAO;
import com.absensi.model.Absensi;

import java.time.LocalTime;
import java.util.List;

public class AbsensiService {

    private final AbsensiDAO dao = new AbsensiDAO();

    public List<Absensi> getAll() {
        return dao.getAll();
    }

    public boolean validasi(Absensi a) {

        if (a.getMahasiswa() == null ||
            a.getMataKuliah() == null ||
            a.getJamMasuk() == null ||
            a.getJamPulang() == null ||
            a.getStatus() == null ||
            a.getStatus().isEmpty()) {
            return false;
        }

        LocalTime masuk = a.getJamMasuk();
        LocalTime pulang = a.getJamPulang();

        return pulang.isAfter(masuk);
    }

    public boolean simpan(Absensi a) {
        if (!validasi(a)) return false;
        dao.insert(a);
        return true;
    }

    public boolean update(Absensi a) {
        if (!validasi(a)) return false;
        dao.update(a);
        return true;
    }

    public void hapus(int id) {
        dao.delete(id);
    }
}
