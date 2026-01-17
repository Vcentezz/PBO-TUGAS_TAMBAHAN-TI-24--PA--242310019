package com.absensi.view;

import com.absensi.model.Absensi;
import com.absensi.model.Mahasiswa;
import com.absensi.model.MataKuliah;
import com.absensi.service.AbsensiService;
import com.absensi.service.MahasiswaService;
import com.absensi.service.MataKuliahService;
import com.github.lgooddatepicker.components.TimePicker;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalTime;

public class FormAbsensi extends JFrame {

    private JComboBox<Mahasiswa> cbMahasiswa;
    private JComboBox<MataKuliah> cbMataKuliah;
    private JComboBox<String> cbStatus;
    private TimePicker tpMasuk, tpPulang;
    private JTable table;
    private DefaultTableModel model;

    private JButton btnSimpan, btnUpdate, btnHapus, btnBatal;

    private AbsensiService absensiService = new AbsensiService();
    private MahasiswaService mahasiswaService = new MahasiswaService();
    private MataKuliahService mataKuliahService = new MataKuliahService();

    private int selectedId = -1;

    public FormAbsensi() {
        setTitle("Form Absensi Mahasiswa");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        loadCombo();
        loadTable();
    }

    private void initUI() {
    setLayout(new BorderLayout(10, 10));

    /* ================= FORM INPUT ================= */
    JPanel panelForm = new JPanel(new GridBagLayout());
    panelForm.setBorder(new TitledBorder("Form Absensi Mahasiswa"));

    GridBagConstraints gbc = new GridBagConstraints();
    gbc.insets = new Insets(8, 10, 8, 10);
    gbc.fill = GridBagConstraints.HORIZONTAL;
    gbc.weightx = 0.5; // KUNCI KESEIMBANGAN

    cbMahasiswa = new JComboBox<>();
    cbMataKuliah = new JComboBox<>();
    cbStatus = new JComboBox<>(new String[]{"Hadir", "Dispen", "Izin", "Sakit", "Alpa"});
    tpMasuk = new TimePicker();
    tpPulang = new TimePicker();

    /* ===== BARIS 1 ===== */
    gbc.gridy = 0;
    gbc.gridx = 0;
    panelForm.add(new JLabel("Mahasiswa"), gbc);
    gbc.gridx = 1;
    panelForm.add(new JLabel("Mata Kuliah"), gbc);

    gbc.gridy = 1;
    gbc.gridx = 0;
    panelForm.add(cbMahasiswa, gbc);
    gbc.gridx = 1;
    panelForm.add(cbMataKuliah, gbc);

    /* ===== BARIS 2 ===== */
    gbc.gridy = 2;
    gbc.gridx = 0;
    panelForm.add(new JLabel("Jam Masuk"), gbc);
    gbc.gridx = 1;
    panelForm.add(new JLabel("Jam Keluar"), gbc);

    gbc.gridy = 3;
    gbc.gridx = 0;
    panelForm.add(tpMasuk, gbc);
    gbc.gridx = 1;
    panelForm.add(tpPulang, gbc);

    /* ===== BARIS 3 ===== */
    gbc.gridy = 4;
    gbc.gridx = 0;
    panelForm.add(new JLabel("Status"), gbc);

    gbc.gridy = 5;
    panelForm.add(cbStatus, gbc);

    add(panelForm, BorderLayout.NORTH);

    /* ================= TABLE ================= */
    model = new DefaultTableModel(
            new String[]{"ID", "Mahasiswa", "Mata Kuliah", "Jam Masuk", "Jam Keluar", "Status"}, 0
    ) {
        public boolean isCellEditable(int r, int c) {
            return false;
        }
    };

    table = new JTable(model);
    table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

    JScrollPane scrollPane = new JScrollPane(table);
    scrollPane.setBorder(new TitledBorder("Data Absensi"));
    add(scrollPane, BorderLayout.CENTER);

    /* ================= BUTTON ================= */
    JPanel panelButton = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 8));
    btnSimpan = new JButton("Simpan");
    btnUpdate = new JButton("Update");
    btnHapus = new JButton("Hapus");
    btnBatal = new JButton("Batal");

    panelButton.add(btnSimpan);
    panelButton.add(btnUpdate);
    panelButton.add(btnHapus);
    panelButton.add(btnBatal);

    add(panelButton, BorderLayout.SOUTH);

    /* ================= EVENT ================= */
    btnSimpan.addActionListener(e -> simpan());
    btnUpdate.addActionListener(e -> update());
    btnHapus.addActionListener(e -> hapus());
    btnBatal.addActionListener(e -> resetForm());

    table.getSelectionModel().addListSelectionListener(e -> isiFormDariTable());
}


    private void loadCombo() {
        mahasiswaService.getAll().forEach(cbMahasiswa::addItem);
        mataKuliahService.getAll().forEach(cbMataKuliah::addItem);
    }

    private void loadTable() {
        model.setRowCount(0);
        absensiService.getAll().forEach(a -> {
            model.addRow(new Object[]{
                    a.getId(),
                    a.getMahasiswa(),
                    a.getMataKuliah(),
                    a.getJamMasuk(),
                    a.getJamPulang(),
                    a.getStatus()
            });
        });
    }

    /* ================= VALIDASI ================= */
    private boolean valid() {
        if (cbMahasiswa.getSelectedItem() == null) {
            showMsg("Mahasiswa wajib dipilih");
            return false;
        }
        if (cbMataKuliah.getSelectedItem() == null) {
            showMsg("Mata kuliah wajib dipilih");
            return false;
        }
        if (tpMasuk.getTime() == null || tpPulang.getTime() == null) {
            showMsg("Jam masuk dan jam keluar wajib diisi");
            return false;
        }

        LocalTime masuk = tpMasuk.getTime();
        LocalTime keluar = tpPulang.getTime();

        if (!keluar.isAfter(masuk)) {
            showMsg("Jam keluar harus lebih besar dari jam masuk");
            return false;
        }
        return true;
    }

    private void simpan() {
        if (!valid()) return;
        absensiService.simpan(buildAbsensi());
        loadTable();
        resetForm();
        showMsg("Data berhasil disimpan");
    }

    private void update() {
        if (selectedId == -1) {
            showMsg("Pilih data di tabel terlebih dahulu");
            return;
        }
        if (!valid()) return;

        Absensi a = buildAbsensi();
        a.setId(selectedId);
        absensiService.update(a);
        loadTable();
        resetForm();
        showMsg("Data berhasil diupdate");
    }

    private void hapus() {
        if (selectedId == -1) {
            showMsg("Pilih data di tabel terlebih dahulu");
            return;
        }
        absensiService.hapus(selectedId);
        loadTable();
        resetForm();
        showMsg("Data berhasil dihapus");
    }

    private void isiFormDariTable() {
        int row = table.getSelectedRow();
        if (row == -1) return;

        selectedId = Integer.parseInt(model.getValueAt(row, 0).toString());
        cbMahasiswa.setSelectedItem(model.getValueAt(row, 1));
        cbMataKuliah.setSelectedItem(model.getValueAt(row, 2));
        tpMasuk.setTime((LocalTime) model.getValueAt(row, 3));
        tpPulang.setTime((LocalTime) model.getValueAt(row, 4));
        cbStatus.setSelectedItem(model.getValueAt(row, 5));
    }

    private Absensi buildAbsensi() {
        Absensi a = new Absensi();
        a.setMahasiswa((Mahasiswa) cbMahasiswa.getSelectedItem());
        a.setMataKuliah((MataKuliah) cbMataKuliah.getSelectedItem());
        a.setJamMasuk(tpMasuk.getTime());
        a.setJamPulang(tpPulang.getTime());
        a.setStatus(cbStatus.getSelectedItem().toString());
        return a;
    }

    private void resetForm() {
        selectedId = -1;
        table.clearSelection();
        tpMasuk.clear();
        tpPulang.clear();
        cbStatus.setSelectedIndex(0);
    }

    private void showMsg(String msg) {
        JOptionPane.showMessageDialog(this, msg);
    }
}
