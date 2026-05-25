package lk8pemlan;

import java.time.LocalDate;
import java.util.*;

public class Peminjaman {
    private String kodeTrans;
    private String nis;
    private String kodeBuku;
    private String tglPinjam;
    private String tglKembali;
    private int status;
    private static final String FILE = "peminjaman.txt";

    public Peminjaman(String kodeTrans, String nis, String kodeBuku, String tglPinjam, String tglKembali, int status) {
        this.kodeTrans = kodeTrans;
        this.nis = nis;
        this.kodeBuku = kodeBuku;
        this.tglPinjam = tglPinjam;
        this.tglKembali = tglKembali;
        this.status = status;
    }

    public String getKodeTrans() { return kodeTrans; }
    public String getNis() { return nis; }
    public String getKodeBuku() { return kodeBuku; }
    public String getTglPinjam() { return tglPinjam; }
    public String getTglKembali() { return tglKembali; }
    public int getStatus() { return status; }

    public static List<Peminjaman> lihat() {
        List<Peminjaman> list = new ArrayList<>();
        FileHandler file = new FileHandler(FILE);

        for (String baris : file.baca()) {
            String[] p = baris.split("\\|");
            if (p.length == 6) {
                int status = 0;
                try {
                    status = Integer.parseInt(p[5]);
                } catch (NumberFormatException e) {
                    status = 0;
                }
                list.add(new Peminjaman(p[0], p[1], p[2], p[3], p[4], status));
            }
        }

        return list;
    }

    public static void simpanSemua(List<Peminjaman> list) {
        FileHandler file = new FileHandler(FILE);
        file.hapusData();

        for (Peminjaman pm : list) {
            file.tulis(pm.kodeTrans + "|" + pm.nis + "|" + pm.kodeBuku + "|" + pm.tglPinjam + "|" + pm.tglKembali + "|" + pm.status);
        }
    }

    public static boolean tanggalValid(String tanggal) {
        try {
            LocalDate.parse(tanggal);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public static void tambah(String kodeTrans, String nis, String kodeBuku, String tglPinjam, String tglKembali) throws Exception {
        if (kodeTrans.isEmpty() || nis.isEmpty() || kodeBuku.isEmpty()) {
            throw new Exception("Kode transaksi, NIS, dan kode buku tidak boleh kosong!");
        }

        if (!tanggalValid(tglPinjam) || !tanggalValid(tglKembali)) {
            throw new Exception("Format tanggal harus yyyy-MM-dd, contoh 2026-05-25");
        }

        for (Peminjaman pm : lihat()) {
            if (pm.kodeTrans.equalsIgnoreCase(kodeTrans)) {
                throw new Exception("Kode transaksi sudah ada!");
            }
        }

        if (Siswa.cari(nis) == null) {
            throw new Exception("NIS tidak ditemukan!");
        }

        String[] kodeArr = kodeBuku.split(",");

        for (String kb : kodeArr) {
            kb = kb.trim();
            if (kb.isEmpty()) {
                continue;
            }

            Buku b = Buku.cari(kb);
            if (b == null) {
                throw new Exception("Kode buku '" + kb + "' tidak ditemukan!");
            }
            if (b.getStok() <= 0) {
                throw new Exception("Stok buku '" + kb + "' habis!");
            }
        }

        List<Buku> semuaBuku = Buku.lihat();
        for (String kb : kodeArr) {
            kb = kb.trim();
            for (Buku b : semuaBuku) {
                if (b.getKodeBuku().equalsIgnoreCase(kb)) {
                    b.setStok(b.getStok() - 1);
                }
            }
        }
        Buku.simpanSemua(semuaBuku);

        FileHandler file = new FileHandler(FILE);
        file.tulis(kodeTrans + "|" + nis + "|" + kodeBuku + "|" + tglPinjam + "|" + tglKembali + "|0");
    }

    public static void kembalikan(String kodeTrans) throws Exception {
        List<Peminjaman> list = lihat();

        for (Peminjaman pm : list) {
            if (pm.kodeTrans.equalsIgnoreCase(kodeTrans)) {
                if (pm.status == 1) {
                    throw new Exception("Buku sudah dikembalikan sebelumnya.");
                }

                pm.status = 1;
                simpanSemua(list);

                List<Buku> semuaBuku = Buku.lihat();
                String[] kodeArr = pm.kodeBuku.split(",");

                for (String kb : kodeArr) {
                    kb = kb.trim();
                    for (Buku b : semuaBuku) {
                        if (b.getKodeBuku().equalsIgnoreCase(kb)) {
                            b.setStok(b.getStok() + 1);
                        }
                    }
                }

                Buku.simpanSemua(semuaBuku);
                return;
            }
        }

        throw new Exception("Kode transaksi tidak ditemukan.");
    }

    public static boolean terlambat(String tglKembali) {
        try {
            LocalDate hariIni = LocalDate.now();
            LocalDate kembali = LocalDate.parse(tglKembali);
            return hariIni.isAfter(kembali);
        } catch (Exception e) {
            return false;
        }
    }
}
