package lk8pemlan;

import javax.swing.*;
import javax.swing.table.*;

public class PegawaiPanel extends JPanel {
    private DefaultTableModel tabelModel;
    private JTable tabel;

    public PegawaiPanel() {
        setLayout(null);
        initUI();
        muatData();
    }

    private void initUI() {
        JLabel lblJudul = new JLabel("Data Pegawai");
        lblJudul.setBounds(10, 10, 200, 25);
        add(lblJudul);

        tabelModel = new DefaultTableModel(new String[]{"ID", "Nama", "Jabatan"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabel = new JTable(tabelModel);
        JScrollPane scroll = new JScrollPane(tabel);
        scroll.setBounds(10, 45, 710, 430);
        add(scroll);

        JButton btnTambah = new JButton("Tambah");
        JButton btnEdit = new JButton("Edit");
        JButton btnHapus = new JButton("Hapus");
        JButton btnRefresh = new JButton("Refresh");
        btnTambah.setBounds(10, 490, 90, 30);
        btnEdit.setBounds(110, 490, 90, 30);
        btnHapus.setBounds(210, 490, 90, 30);
        btnRefresh.setBounds(310, 490, 90, 30);
        add(btnTambah); add(btnEdit); add(btnHapus); add(btnRefresh);
        btnTambah.addActionListener(e -> dialogTambah());
        btnEdit.addActionListener(e -> dialogEdit());
        btnHapus.addActionListener(e -> hapus());
        btnRefresh.addActionListener(e -> muatData());
    }

    private void muatData() {
        tabelModel.setRowCount(0);
        for (Pegawai p : Pegawai.lihat()) {
            tabelModel.addRow(new Object[]{p.getIdPegawai(), p.getNama(), p.getJabatan()});
        }
    }

    private void dialogTambah() {
        JTextField tfId = new JTextField();
        JTextField tfNama = new JTextField();
        JTextField tfJabatan = new JTextField();
        Object[] fields = {"ID:", tfId, "Nama:", tfNama, "Jabatan:", tfJabatan};
        int opt = JOptionPane.showConfirmDialog(this, fields, "Tambah Pegawai", JOptionPane.OK_CANCEL_OPTION);
        if (opt == JOptionPane.OK_OPTION) {
            try {
                Pegawai.tambah(tfId.getText().trim(), tfNama.getText().trim(), tfJabatan.getText().trim());
                muatData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void dialogEdit() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) { JOptionPane.showMessageDialog(this, "Pilih pegawai dulu!"); return; }
        String id = tabelModel.getValueAt(baris, 0).toString();
        JTextField tfNama = new JTextField(tabelModel.getValueAt(baris, 1).toString());
        JTextField tfJabatan = new JTextField(tabelModel.getValueAt(baris, 2).toString());
        Object[] fields = {"ID: " + id, "Nama:", tfNama, "Jabatan:", tfJabatan};
        int opt = JOptionPane.showConfirmDialog(this, fields, "Edit Pegawai", JOptionPane.OK_CANCEL_OPTION);
        if (opt == JOptionPane.OK_OPTION) {
            try {
                Pegawai.edit(id, tfNama.getText().trim(), tfJabatan.getText().trim());
                muatData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void hapus() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) { JOptionPane.showMessageDialog(this, "Pilih pegawai dulu!"); return; }
        String id = tabelModel.getValueAt(baris, 0).toString();
        int yakin = JOptionPane.showConfirmDialog(this, "Hapus pegawai " + id + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (yakin == JOptionPane.YES_OPTION) {
            try {
                Pegawai.hapus(id);
                muatData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
