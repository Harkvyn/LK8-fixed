package lk8pemlan;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private JPanel contentPanel;
    private Auth auth;

    public MainFrame(Auth auth) {
        this.auth = auth;
        setTitle("Aplikasi Perpustakaan - LK 8 Pemlan");
        setSize(900, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        initUI();
    }

    private void initUI() {
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(null);
        menuPanel.setBounds(0, 0, 150, 650);
        menuPanel.setBackground(new Color(230, 230, 230));
        add(menuPanel);

        JLabel lblRole = new JLabel("Role: " + auth.getRole());
        lblRole.setBounds(10, 10, 130, 25);
        menuPanel.add(lblRole);

        JButton btnJenis = new JButton("Jenis");
        JButton btnBuku = new JButton("Buku");
        JButton btnSiswa = new JButton("Siswa");
        JButton btnPegawai = new JButton("Pegawai");
        JButton btnPinjam = new JButton("Pinjam");
        JButton btnLaporan = new JButton("Laporan");
        JButton btnLogout = new JButton("Logout");

        btnJenis.setBounds(10, 50, 120, 35);
        btnBuku.setBounds(10, 95, 120, 35);
        btnSiswa.setBounds(10, 140, 120, 35);
        btnPegawai.setBounds(10, 185, 120, 35);
        btnPinjam.setBounds(10, 230, 120, 35);
        btnLaporan.setBounds(10, 275, 120, 35);
        btnLogout.setBounds(10, 520, 120, 35);

        menuPanel.add(btnJenis);
        menuPanel.add(btnBuku);
        menuPanel.add(btnSiswa);
        menuPanel.add(btnPegawai);
        menuPanel.add(btnPinjam);
        menuPanel.add(btnLaporan);
        menuPanel.add(btnLogout);

        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBounds(160, 10, 720, 590);
        add(contentPanel);

        btnJenis.addActionListener(e -> gantiPanel(new JenisPanel()));
        btnBuku.addActionListener(e -> gantiPanel(new BukuPanel()));
        btnSiswa.addActionListener(e -> gantiPanel(new SiswaPanel()));
        btnPegawai.addActionListener(e -> gantiPanel(new PegawaiPanel()));
        btnPinjam.addActionListener(e -> gantiPanel(new PeminjamanPanel()));
        btnLaporan.addActionListener(e -> gantiPanel(new LaporanPanel()));
        btnLogout.addActionListener(e -> logout());

        if (auth.getRole().equals("default")) {
            btnPegawai.setEnabled(false);
        }

        gantiPanel(new BukuPanel());
    }

    private void gantiPanel(JPanel panel) {
        contentPanel.removeAll();
        contentPanel.add(panel, BorderLayout.CENTER);
        contentPanel.revalidate();
        contentPanel.repaint();
    }

    private void logout() {
        auth.logout();
        dispose();
        new LoginFrame().setVisible(true);
    }
}
