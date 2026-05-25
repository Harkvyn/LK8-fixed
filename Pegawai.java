package lk8pemlan;

import java.util.*;

public class Pegawai {
    private String idPegawai;
    private String nama;
    private String jabatan;
    private static final String FILE = "pegawai.txt";

    public Pegawai(String idPegawai, String nama, String jabatan) {
        this.idPegawai = idPegawai;
        this.nama = nama;
        this.jabatan = jabatan;
    }

    public String getIdPegawai() {
        return idPegawai;
    }

    public String getNama() {
        return nama;
    }

    public String getJabatan() {
        return jabatan;
    }

    public static List<Pegawai> lihat() {
        List<Pegawai> list = new ArrayList<>();
        FileHandler file = new FileHandler(FILE);

        for (String baris : file.baca()) {
            String[] p = baris.split("\\|");
            if (p.length == 3) {
                list.add(new Pegawai(p[0], p[1], p[2]));
            }
        }

        return list;
    }

    public static void simpanSemua(List<Pegawai> list) {
        FileHandler file = new FileHandler(FILE);
        file.hapusData();

        for (Pegawai p : list) {
            file.tulis(p.idPegawai + "|" + p.nama + "|" + p.jabatan);
        }
    }

    public static void tambah(String id, String nama, String jabatan) throws Exception {
        if (id.isEmpty() || nama.isEmpty() || jabatan.isEmpty()) {
            throw new Exception("ID, nama, dan jabatan tidak boleh kosong!");
        }

        for (Pegawai p : lihat()) {
            if (p.idPegawai.equalsIgnoreCase(id)) {
                throw new Exception("ID pegawai sudah ada!");
            }
        }

        FileHandler file = new FileHandler(FILE);
        file.tulis(id + "|" + nama + "|" + jabatan);
    }

    public static void edit(String id, String namaBaru, String jabatanBaru) throws Exception {
        List<Pegawai> list = lihat();

        for (Pegawai p : list) {
            if (p.idPegawai.equalsIgnoreCase(id)) {
                if (!namaBaru.isEmpty()) {
                    p.nama = namaBaru;
                }
                if (!jabatanBaru.isEmpty()) {
                    p.jabatan = jabatanBaru;
                }
                simpanSemua(list);
                return;
            }
        }

        throw new Exception("ID pegawai tidak ditemukan.");
    }

    public static void hapus(String id) throws Exception {
        List<Pegawai> list = lihat();
        boolean dihapus = list.removeIf(p -> p.idPegawai.equalsIgnoreCase(id));

        if (!dihapus) {
            throw new Exception("ID pegawai tidak ditemukan.");
        }

        simpanSemua(list);
    }

    @Override
    public String toString() {
        return idPegawai + " - " + nama;
    }
}
