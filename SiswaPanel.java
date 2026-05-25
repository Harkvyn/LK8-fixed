package lk8pemlan;

import javax.swing.*;
import javax.swing.table.*;

public class SiswaPanel extends JPanel {
    private DefaultTableModel tabelModel;
    private JTable tabel;

    public SiswaPanel() {
        setLayout(null);
        initUI();
        muatData();
    }

    private void initUI() {
        JLabel lblJudul = new JLabel("Data Siswa");
        lblJudul.setBounds(10, 10, 200, 25);
        add(lblJudul);

        tabelModel = new DefaultTableModel(new String[]{"NIS", "Nama", "Kelas"}, 0) {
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
        for (Siswa s : Siswa.lihat()) {
            tabelModel.addRow(new Object[]{s.getNIS(), s.getNama(), s.getKelas()});
        }
    }

    private void dialogTambah() {
        JTextField tfNis = new JTextField();
        JTextField tfNama = new JTextField();
        JTextField tfKelas = new JTextField();
        Object[] fields = {"NIS:", tfNis, "Nama:", tfNama, "Kelas:", tfKelas};
        int opt = JOptionPane.showConfirmDialog(this, fields, "Tambah Siswa", JOptionPane.OK_CANCEL_OPTION);
        if (opt == JOptionPane.OK_OPTION) {
            try {
                Siswa.tambah(tfNis.getText().trim(), tfNama.getText().trim(), tfKelas.getText().trim());
                muatData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void dialogEdit() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) { JOptionPane.showMessageDialog(this, "Pilih siswa dulu!"); return; }
        String nis = tabelModel.getValueAt(baris, 0).toString();
        JTextField tfNama = new JTextField(tabelModel.getValueAt(baris, 1).toString());
        JTextField tfKelas = new JTextField(tabelModel.getValueAt(baris, 2).toString());
        Object[] fields = {"NIS: " + nis, "Nama:", tfNama, "Kelas:", tfKelas};
        int opt = JOptionPane.showConfirmDialog(this, fields, "Edit Siswa", JOptionPane.OK_CANCEL_OPTION);
        if (opt == JOptionPane.OK_OPTION) {
            try {
                Siswa.edit(nis, tfNama.getText().trim(), tfKelas.getText().trim());
                muatData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void hapus() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) { JOptionPane.showMessageDialog(this, "Pilih siswa dulu!"); return; }
        String nis = tabelModel.getValueAt(baris, 0).toString();
        int yakin = JOptionPane.showConfirmDialog(this, "Hapus siswa " + nis + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (yakin == JOptionPane.YES_OPTION) {
            try {
                Siswa.hapus(nis);
                muatData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
