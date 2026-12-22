import java.util.ArrayList;

interface PengamatStok {
    void beriNotifikasi(String jenis, int stok);
}

class PetugasSpbu implements PengamatStok {
    @Override
    public void beriNotifikasi(String jenis, int stok) {
        System.out.println("Petugas SPBU: periksa stok " + jenis + " (" + stok + " L).");
    }
}

class PengelolaSpbu implements PengamatStok {
    @Override
    public void beriNotifikasi(String jenis, int stok) {
        System.out.println("Pengelola SPBU: jadwalkan pengiriman " + jenis + " (" + stok + " L).");
    }
}

class StokBbm {
    private String jenis;
    private int stok;
    private int batas;
    private ArrayList<PengamatStok> pengamat = new ArrayList<>();

    public StokBbm(String jenis, int stok, int batas) {
        if (stok < 0 || batas < 0) {
            throw new IllegalArgumentException("Stok dan batas tidak boleh negatif");
        }
        this.jenis = jenis;
        this.stok = stok;
        this.batas = batas;
    }

    public void daftarPengamat(PengamatStok pengamat) {
        if (pengamat == null) {
            throw new IllegalArgumentException("Pengamat wajib diisi");
        }
        if (!this.pengamat.contains(pengamat)) {
            this.pengamat.add(pengamat);
        }
    }

    public void lepasPengamat(PengamatStok pengamat) {
        this.pengamat.remove(pengamat);
    }

    public void kurangiStok(int jumlah) {
        if (jumlah <= 0 || jumlah > stok) {
            throw new IllegalArgumentException("Jumlah pengisian di luar stok tersedia");
        }

        stok -= jumlah;
        System.out.println("Pengisian " + jumlah + " L");
        System.out.println("Sisa " + jenis + ": " + stok + " L");

        if (stok <= batas) {
            kirimNotifikasi();
        }
        System.out.println();
    }

    private void kirimNotifikasi() {
        for (PengamatStok penerima : pengamat) {
            penerima.beriNotifikasi(jenis, stok);
        }
    }
}

public class MainObserver {
    public static void main(String[] args) {
        int stokAwal = 100;
        int batasMinimum = 30;
        StokBbm stok = new StokBbm("Pertamax", stokAwal, batasMinimum);
        PengamatStok petugas = new PetugasSpbu();
        PengamatStok pengelola = new PengelolaSpbu();

        stok.daftarPengamat(petugas);
        stok.daftarPengamat(pengelola);

        System.out.println("SIMULASI OBSERVER SPBU");
        System.out.println("Stok awal Pertamax: " + stokAwal + " L. Batas minimum: " + batasMinimum + " L.");
        System.out.println();

        stok.kurangiStok(40);
        stok.kurangiStok(35);

        stok.lepasPengamat(petugas);
        System.out.println("Petugas SPBU dilepas dari daftar pengamat.");
        stok.kurangiStok(10);
    }
}

