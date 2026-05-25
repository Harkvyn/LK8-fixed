package lk8pemlan;

import javax.swing.*;
import javax.swing.table.*;

public class JenisPanel extends JPanel {
    private DefaultTableModel tabelModel;
    private JTable tabel;

    public JenisPanel() {
        setLayout(null);
        initUI();
        muatData();
    }

    private void initUI() {
        JLabel lblJudul = new JLabel("Data Jenis Buku");
        lblJudul.setBounds(10, 10, 200, 25);
        add(lblJudul);

        tabelModel = new DefaultTableModel(new String[]{"Kode", "Nama Jenis"}, 0) {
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
        for (JenisBuku j : JenisBuku.lihat()) {
            tabelModel.addRow(new Object[]{j.getKodeJenis(), j.getNamaJenis()});
        }
    }

    private void dialogTambah() {
        JTextField tfKode = new JTextField();
        JTextField tfNama = new JTextField();
        Object[] fields = {"Kode:", tfKode, "Nama Jenis:", tfNama};
        int opt = JOptionPane.showConfirmDialog(this, fields, "Tambah Jenis", JOptionPane.OK_CANCEL_OPTION);
        if (opt == JOptionPane.OK_OPTION) {
            try {
                JenisBuku.tambah(tfKode.getText().trim(), tfNama.getText().trim());
                muatData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void dialogEdit() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data dulu!");
            return;
        }
        String kode = tabelModel.getValueAt(baris, 0).toString();
        JTextField tfNama = new JTextField(tabelModel.getValueAt(baris, 1).toString());
        Object[] fields = {"Kode: " + kode, "Nama Baru:", tfNama};
        int opt = JOptionPane.showConfirmDialog(this, fields, "Edit Jenis", JOptionPane.OK_CANCEL_OPTION);
        if (opt == JOptionPane.OK_OPTION) {
            try {
                JenisBuku.edit(kode, tfNama.getText().trim());
                muatData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void hapus() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih data dulu!");
            return;
        }
        String kode = tabelModel.getValueAt(baris, 0).toString();
        int yakin = JOptionPane.showConfirmDialog(this, "Hapus jenis " + kode + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (yakin == JOptionPane.YES_OPTION) {
            try {
                JenisBuku.hapus(kode);
                muatData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
