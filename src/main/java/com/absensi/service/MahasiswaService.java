package com.absensi.service;

import java.util.List;

import com.absensi.dao.MahasiswaDAO;
import com.absensi.model.Mahasiswa;

public class MahasiswaService {

    private MahasiswaDAO dao = new MahasiswaDAO();

    public List<Mahasiswa> getAll() {
        return dao.getAll();
    }

    public Mahasiswa findByName(String nama) {
        return getAll().stream()
                .filter(m -> m.getNama().equals(nama))
                .findFirst()
                .orElse(null);
    }
}
