package com.absensi.model;

import java.time.LocalTime;

public class Absensi {

    private int id;
    private Mahasiswa mahasiswa;
    private MataKuliah mataKuliah;
    private LocalTime jamMasuk;
    private LocalTime jamPulang;
    private String status;

    public Absensi() {}

    public Absensi(int id, Mahasiswa mahasiswa, MataKuliah mataKuliah,
                   LocalTime jamMasuk, LocalTime jamPulang, String status) {
        this.id = id;
        this.mahasiswa = mahasiswa;
        this.mataKuliah = mataKuliah;
        this.jamMasuk = jamMasuk;
        this.jamPulang = jamPulang;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public Mahasiswa getMahasiswa() {
        return mahasiswa;
    }

    public MataKuliah getMataKuliah() {
        return mataKuliah;
    }

    public LocalTime getJamMasuk() {
        return jamMasuk;
    }

    public LocalTime getJamPulang() {
        return jamPulang;
    }

    public String getStatus() {
        return status;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setMahasiswa(Mahasiswa mahasiswa) {
        this.mahasiswa = mahasiswa;
    }

    public void setMataKuliah(MataKuliah mataKuliah) {
        this.mataKuliah = mataKuliah;
    }

    public void setJamMasuk(LocalTime jamMasuk) {
        this.jamMasuk = jamMasuk;
    }

    public void setJamPulang(LocalTime jamPulang) {
        this.jamPulang = jamPulang;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
