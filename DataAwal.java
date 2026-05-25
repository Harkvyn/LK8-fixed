package lk8pemlan;

public class DataAwal {
    public static void buatJikaKosong() {
        try {
            if (JenisBuku.lihat().isEmpty()) {
                JenisBuku.tambah("J001", "Novel");
                JenisBuku.tambah("J002", "Pelajaran");
                JenisBuku.tambah("J003", "Komik");
            }

            if (Buku.lihat().isEmpty()) {
                Buku.tambah("B001", "Laskar Pelangi", "J001", 5);
                Buku.tambah("B002", "Matematika Dasar", "J002", 3);
                Buku.tambah("B003", "Doraemon", "J003", 4);
            }

            if (Siswa.lihat().isEmpty()) {
                Siswa.tambah("S001", "Budi", "10A");
                Siswa.tambah("S002", "Ani", "10B");
            }

            if (Pegawai.lihat().isEmpty()) {
                Pegawai.tambah("P001", "Pak Hanif", "Admin");
            }
        } catch (Exception e) {
            System.out.println("Data awal gagal dibuat: " + e.getMessage());
        }
    }
}
