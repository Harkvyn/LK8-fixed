package lk8pemlan;

import java.util.*;

public class Laporan {
    public static List<Peminjaman> semuaPeminjaman() {
        return Peminjaman.lihat();
    }

    public static List<Peminjaman> belumDikembalikan() {
        List<Peminjaman> hasil = new ArrayList<>();
        for (Peminjaman p : Peminjaman.lihat()) {
            if (p.getStatus() == 0) {
                hasil.add(p);
            }
        }
        return hasil;
    }

    public static List<Peminjaman> terlambat() {
        List<Peminjaman> hasil = new ArrayList<>();
        for (Peminjaman p : Peminjaman.lihat()) {
            if (p.getStatus() == 0 && Peminjaman.terlambat(p.getTglKembali())) {
                hasil.add(p);
            }
        }
        return hasil;
    }
}
