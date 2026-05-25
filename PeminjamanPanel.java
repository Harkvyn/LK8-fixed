package lk8pemlan;

import javax.swing.*;
import javax.swing.table.*;
import java.time.LocalDate;

public class PeminjamanPanel extends JPanel {
    private DefaultTableModel tabelModel;
    private JTable tabel;

    public PeminjamanPanel() {
        setLayout(null);
        initUI();
        muatData();
    }

    private void initUI() {
        JLabel lblJudul = new JLabel("Data Peminjaman");
        lblJudul.setBounds(10, 10, 200, 25);
        add(lblJudul);

        tabelModel = new DefaultTableModel(new String[]{"Kode Trans", "NIS", "Kode Buku", "Tgl Pinjam", "Tgl Kembali", "Status"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabel = new JTable(tabelModel);
        JScrollPane scroll = new JScrollPane(tabel);
        scroll.setBounds(10, 45, 710, 430);
        add(scroll);

        JButton btnTambah = new JButton("Pinjam");
        JButton btnKembali = new JButton("Kembalikan");
        JButton btnRefresh = new JButton("Refresh");

        btnTambah.setBounds(10, 490, 110, 30);
        btnKembali.setBounds(130, 490, 120, 30);
        btnRefresh.setBounds(260, 490, 100, 30);

        add(btnTambah); add(btnKembali); add(btnRefresh);

        btnTambah.addActionListener(e -> dialogTambah());
        btnKembali.addActionListener(e -> prosesKembali());
        btnRefresh.addActionListener(e -> muatData());
    }

    private void muatData() {
        tabelModel.setRowCount(0);
        for (Peminjaman p : Peminjaman.lihat()) {
            String status = "Dipinjam";
            if (p.getStatus() == 1) {
                status = "Dikembalikan";
            } else if (Peminjaman.terlambat(p.getTglKembali())) {
                status = "Terlambat";
            }
            tabelModel.addRow(new Object[]{p.getKodeTrans(), p.getNis(), p.getKodeBuku(), p.getTglPinjam(), p.getTglKembali(), status});
        }
    }

    private void dialogTambah() {
        JTextField tfKode = new JTextField();
        JTextField tfNis = new JTextField();
        JTextField tfBuku = new JTextField();
        JTextField tfPinjam = new JTextField(LocalDate.now().toString());
        JTextField tfKembali = new JTextField(LocalDate.now().plusDays(7).toString());

        JLabel info = new JLabel("<html>Kode buku boleh lebih dari satu, pisahkan dengan koma.<br>Contoh: B001,B002</html>");

        Object[] fields = {
            "Kode Transaksi:", tfKode,
            "NIS:", tfNis,
            "Kode Buku:", tfBuku,
            info,
            "Tanggal Pinjam yyyy-MM-dd:", tfPinjam,
            "Tanggal Kembali yyyy-MM-dd:", tfKembali
        };

        int opt = JOptionPane.showConfirmDialog(this, fields, "Tambah Peminjaman", JOptionPane.OK_CANCEL_OPTION);
        if (opt == JOptionPane.OK_OPTION) {
            try {
                Peminjaman.tambah(tfKode.getText().trim(), tfNis.getText().trim(), tfBuku.getText().trim(), tfPinjam.getText().trim(), tfKembali.getText().trim());
                muatData();
                JOptionPane.showMessageDialog(this, "Peminjaman berhasil ditambahkan.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void prosesKembali() {
        int baris = tabel.getSelectedRow();
        if (baris < 0) {
            JOptionPane.showMessageDialog(this, "Pilih transaksi dulu!");
            return;
        }
        String kode = tabelModel.getValueAt(baris, 0).toString();
        int yakin = JOptionPane.showConfirmDialog(this, "Kembalikan transaksi " + kode + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (yakin == JOptionPane.YES_OPTION) {
            try {
                Peminjaman.kembalikan(kode);
                muatData();
                JOptionPane.showMessageDialog(this, "Buku berhasil dikembalikan.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
