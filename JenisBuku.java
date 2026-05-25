package lk8pemlan;

import java.util.*;

public class JenisBuku {
    private String kodeJenis;
    private String namaJenis;
    private static final String FILE = "jenis_buku.txt";

    public JenisBuku(String kodeJenis, String namaJenis) {
        this.kodeJenis = kodeJenis;
        this.namaJenis = namaJenis;
    }

    public String getKodeJenis() {
        return kodeJenis;
    }

    public String getNamaJenis() {
        return namaJenis;
    }

    public void setNamaJenis(String namaJenis) {
        this.namaJenis = namaJenis;
    }

    public static List<JenisBuku> lihat() {
        List<JenisBuku> list = new ArrayList<>();
        FileHandler file = new FileHandler(FILE);

        for (String baris : file.baca()) {
            String[] p = baris.split("\\|");
            if (p.length == 2) {
                list.add(new JenisBuku(p[0], p[1]));
            }
        }

        return list;
    }

    public static void simpanSemua(List<JenisBuku> list) {
        FileHandler file = new FileHandler(FILE);
        file.hapusData();

        for (JenisBuku j : list) {
            file.tulis(j.kodeJenis + "|" + j.namaJenis);
        }
    }

    public static void tambah(String kode, String nama) throws Exception {
        if (kode.isEmpty() || nama.isEmpty()) {
            throw new Exception("Kode dan nama jenis tidak boleh kosong!");
        }

        for (JenisBuku j : lihat()) {
            if (j.kodeJenis.equalsIgnoreCase(kode)) {
                throw new Exception("Kode jenis '" + kode + "' sudah ada!");
            }
        }

        FileHandler file = new FileHandler(FILE);
        file.tulis(kode + "|" + nama);
    }

    public static void edit(String kode, String namaBaru) throws Exception {
        List<JenisBuku> list = lihat();

        for (JenisBuku j : list) {
            if (j.kodeJenis.equalsIgnoreCase(kode)) {
                if (!namaBaru.isEmpty()) {
                    j.namaJenis = namaBaru;
                }
                simpanSemua(list);
                return;
            }
        }

        throw new Exception("Kode jenis '" + kode + "' tidak ditemukan.");
    }

    public static void hapus(String kode) throws Exception {
        for (Buku b : Buku.lihat()) {
            if (b.getJenisBuku().getKodeJenis().equalsIgnoreCase(kode)) {
                throw new Exception("Jenis buku masih dipakai oleh data buku!");
            }
        }

        List<JenisBuku> list = lihat();
        boolean dihapus = list.removeIf(j -> j.kodeJenis.equalsIgnoreCase(kode));

        if (!dihapus) {
            throw new Exception("Kode jenis '" + kode + "' tidak ditemukan.");
        }

        simpanSemua(list);
    }

    public static JenisBuku cari(String kode) {
        for (JenisBuku j : lihat()) {
            if (j.kodeJenis.equalsIgnoreCase(kode)) {
                return j;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return kodeJenis + " - " + namaJenis;
    }
}
