package lk8pemlan;

import javax.swing.*;
import javax.swing.table.*;
import java.util.*;

public class LaporanPanel extends JPanel {
    private DefaultTableModel tabelModel;
    private JTable tabel;

    public LaporanPanel() {
        setLayout(null);
        initUI();
        muatData(Laporan.semuaPeminjaman());
    }

    private void initUI() {
        JLabel lblJudul = new JLabel("Laporan Peminjaman");
        lblJudul.setBounds(10, 10, 200, 25);
        add(lblJudul);

        tabelModel = new DefaultTableModel(new String[]{"Kode Trans", "NIS", "Kode Buku", "Tgl Pinjam", "Tgl Kembali", "Status"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabel = new JTable(tabelModel);
        JScrollPane scroll = new JScrollPane(tabel);
        scroll.setBounds(10, 45, 710, 430);
        add(scroll);

        JButton btnSemua = new JButton("Semua");
        JButton btnBelum = new JButton("Belum Kembali");
        JButton btnTerlambat = new JButton("Terlambat");

        btnSemua.setBounds(10, 490, 100, 30);
        btnBelum.setBounds(120, 490, 140, 30);
        btnTerlambat.setBounds(270, 490, 120, 30);

        add(btnSemua); add(btnBelum); add(btnTerlambat);

        btnSemua.addActionListener(e -> muatData(Laporan.semuaPeminjaman()));
        btnBelum.addActionListener(e -> muatData(Laporan.belumDikembalikan()));
        btnTerlambat.addActionListener(e -> muatData(Laporan.terlambat()));
    }

    private void muatData(List<Peminjaman> data) {
        tabelModel.setRowCount(0);
        for (Peminjaman p : data) {
            String status = "Dipinjam";
            if (p.getStatus() == 1) {
                status = "Dikembalikan";
            } else if (Peminjaman.terlambat(p.getTglKembali())) {
                status = "Terlambat";
            }
            tabelModel.addRow(new Object[]{p.getKodeTrans(), p.getNis(), p.getKodeBuku(), p.getTglPinjam(), p.getTglKembali(), status});
        }
    }
}
