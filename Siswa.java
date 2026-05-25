package lk8pemlan;

import java.util.*;

public class Siswa {
    private String NIS;
    private String nama;
    private String kelas;
    private static final String FILE = "siswa.txt";

    public Siswa(String NIS, String nama, String kelas) {
        this.NIS = NIS;
        this.nama = nama;
        this.kelas = kelas;
    }

    public String getNIS() {
        return NIS;
    }

    public String getNama() {
        return nama;
    }

    public String getKelas() {
        return kelas;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setKelas(String kelas) {
        this.kelas = kelas;
    }

    public static List<Siswa> lihat() {
        List<Siswa> list = new ArrayList<>();
        FileHandler file = new FileHandler(FILE);

        for (String baris : file.baca()) {
            String[] p = baris.split("\\|");
            if (p.length == 3) {
                list.add(new Siswa(p[0], p[1], p[2]));
            }
        }

        return list;
    }

    public static void simpanSemua(List<Siswa> list) {
        FileHandler file = new FileHandler(FILE);
        file.hapusData();

        for (Siswa s : list) {
            file.tulis(s.NIS + "|" + s.nama + "|" + s.kelas);
        }
    }

    public static void tambah(String nis, String nama, String kelas) throws Exception {
        if (nis.isEmpty() || nama.isEmpty() || kelas.isEmpty()) {
            throw new Exception("NIS, nama, dan kelas tidak boleh kosong!");
        }

        for (Siswa s : lihat()) {
            if (s.NIS.equalsIgnoreCase(nis)) {
                throw new Exception("NIS '" + nis + "' sudah ada!");
            }
        }

        FileHandler file = new FileHandler(FILE);
        file.tulis(nis + "|" + nama + "|" + kelas);
    }

    public static void edit(String nis, String namaBaru, String kelasBaru) throws Exception {
        List<Siswa> list = lihat();

        for (Siswa s : list) {
            if (s.NIS.equalsIgnoreCase(nis)) {
                if (!namaBaru.isEmpty()) {
                    s.nama = namaBaru;
                }
                if (!kelasBaru.isEmpty()) {
                    s.kelas = kelasBaru;
                }
                simpanSemua(list);
                return;
            }
        }

        throw new Exception("NIS '" + nis + "' tidak ditemukan.");
    }

    public static void hapus(String nis) throws Exception {
        for (Peminjaman pm : Peminjaman.lihat()) {
            if (pm.getNis().equalsIgnoreCase(nis)) {
                throw new Exception("Siswa masih punya data peminjaman!");
            }
        }

        List<Siswa> list = lihat();
        boolean dihapus = list.removeIf(s -> s.NIS.equalsIgnoreCase(nis));

        if (!dihapus) {
            throw new Exception("NIS '" + nis + "' tidak ditemukan.");
        }

        simpanSemua(list);
    }

    public static Siswa cari(String nis) {
        for (Siswa s : lihat()) {
            if (s.NIS.equalsIgnoreCase(nis)) {
                return s;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return NIS + " - " + nama;
    }
}
