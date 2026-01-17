package com.absensi.service;

import java.util.List;

import com.absensi.dao.MataKuliahDAO;
import com.absensi.model.MataKuliah;

public class MataKuliahService {

    private MataKuliahDAO dao = new MataKuliahDAO();

    public List<MataKuliah> getAll() {
        return dao.getAll();
    }

    public MataKuliah findByName(String nama) {
        return getAll().stream()
                .filter(mk -> mk.getNama().equals(nama))
                .findFirst()
                .orElse(null);
    }
}
