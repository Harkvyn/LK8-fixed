package lk8pemlan;

import javax.swing.*;
import javax.swing.table.*;
import java.util.List;

public class BukuPanel extends JPanel {
    private DefaultTableModel tabelModel;
    private JTable tabel;

    public BukuPanel() {
        setLayout(null);
        initUI();
        muatData();
    }

    private void initUI() {
        JLabel lblJudul = new JLabel("Data Buku");
        lblJudul.setBounds(10, 10, 200, 25);
        add(lblJudul);

        tabelModel = new DefaultTableModel(new String[]{"Kode", "Judul", "Jenis", "Stok"}, 0) {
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
        for (Buku b : Buku.lihat()) {
            tabelModel.addRow(new Object[]{b.getKodeBuku(), b.getJudul(), b.getJenisBuku().getNamaJenis(), b.getStok()});
        }
    }

    private void dialogTambah() {
        JTextField tfKode = new JTextField();
        JTextField tfJudul = new JTextField();
        JTextField tfStok = new JTextField("0");
        List<JenisBuku> jenisList = JenisBuku.lihat();
        JComboBox<JenisBuku> cbJenis = new JComboBox<>(jenisList.toArray(new JenisBuku[0]));

        Object[] fields = {"Kode Buku:", tfKode, "Judul:", tfJudul, "Jenis:", cbJenis, "Stok:", tfStok};
        int opt = JOptionPane.showConfirmDialog(this, fields, "Tambah Buku", JOptionPane.OK_CANCEL_OPTION);
        if (opt == JOptionPane.OK_OPTION) {
            try {
                JenisBuku jenis = (JenisBuku) cbJenis.getSelectedItem();
                if (jenis == null) throw new Exception("Jenis buku masih kosong. Tambahkan jenis dulu!");
                int stok = Integer.parseInt(tfStok.getText().trim());
                Buku.tambah(tfKode.getText().trim(), tfJudul.getText().trim(), jenis.getKodeJenis(), stok);
                muatData();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Stok harus angka!", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void dialogEdit() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih buku dulu!");
            return;
        }
        String kode = tabelModel.getValueAt(baris, 0).toString();
        JTextField tfJudul = new JTextField(tabelModel.getValueAt(baris, 1).toString());
        JTextField tfStok = new JTextField(tabelModel.getValueAt(baris, 3).toString());
        List<JenisBuku> jenisList = JenisBuku.lihat();
        JComboBox<JenisBuku> cbJenis = new JComboBox<>(jenisList.toArray(new JenisBuku[0]));

        Object[] fields = {"Kode: " + kode, "Judul:", tfJudul, "Jenis:", cbJenis, "Stok:", tfStok};
        int opt = JOptionPane.showConfirmDialog(this, fields, "Edit Buku", JOptionPane.OK_CANCEL_OPTION);
        if (opt == JOptionPane.OK_OPTION) {
            try {
                JenisBuku jenis = (JenisBuku) cbJenis.getSelectedItem();
                if (jenis == null) throw new Exception("Pilih jenis buku!");
                int stok = Integer.parseInt(tfStok.getText().trim());
                Buku.edit(kode, tfJudul.getText().trim(), jenis.getKodeJenis(), stok);
                muatData();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Stok harus angka!", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void hapus() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih buku dulu!");
            return;
        }
        String kode = tabelModel.getValueAt(baris, 0).toString();
        int yakin = JOptionPane.showConfirmDialog(this, "Hapus buku " + kode + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (yakin == JOptionPane.YES_OPTION) {
            try {
                Buku.hapus(kode);
                muatData();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
