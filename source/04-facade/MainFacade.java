class BBM {
    private String nama;
    private int hargaPerLiter;
    private int stok;

    public BBM(String nama, int hargaPerLiter, int stok) {
        this.nama = nama;
        this.hargaPerLiter = hargaPerLiter;
        this.stok = stok;
    }

    public String getNama() {
        return nama;
    }

    public int getHargaPerLiter() {
        return hargaPerLiter;
    }

    public int getStok() {
        return stok;
    }

    public void kurangiStok(int liter) {
        stok = stok - liter;
    }
}

class Kasir {
    public boolean bayar(int total, int uangTunai) {
        return uangTunai >= total;
    }
}

class PompaBBM {
    public void isi(BBM bbm, int liter) {
        bbm.kurangiStok(liter);
    }
}

class PencetakStruk {
    public void cetak(BBM bbm, int liter, int total, int kembalian) {
        System.out.println(bbm.getNama() + " | " + liter + " liter | Rp"
                + bbm.getHargaPerLiter() + " per liter");
        System.out.println("Total Rp" + total + " | Kembalian Rp" + kembalian
                + " | Sisa stok " + bbm.getStok() + " liter");
    }
}

class TransaksiSPBUFacade {
    private Kasir kasir = new Kasir();
    private PompaBBM pompa = new PompaBBM();
    private PencetakStruk pencetak = new PencetakStruk();

    public boolean transaksi(BBM bbm, int liter, int uangTunai) {
        if (liter <= 0 || liter > bbm.getStok()) {
            System.out.println(bbm.getNama() + ": jumlah liter tidak tersedia.");
            return false;
        }

        int total = liter * bbm.getHargaPerLiter();
        if (!kasir.bayar(total, uangTunai)) {
            System.out.println(bbm.getNama() + ": uang kurang. Stok tetap "
                    + bbm.getStok() + " liter.");
            return false;
        }

        pompa.isi(bbm, liter);
        pencetak.cetak(bbm, liter, total, uangTunai - total);
        return true;
    }
}

public class MainFacade {
    public static void main(String[] args) {
        BBM pertalite = new BBM("Pertalite", 10000, 100);
        BBM pertamax = new BBM("Pertamax", 15950, 40);
        BBM pertamaxTurbo = new BBM("Pertamax Turbo", 19600, 20);
        TransaksiSPBUFacade spbu = new TransaksiSPBUFacade();

        System.out.println("SIMULASI TRANSAKSI SPBU");
        spbu.transaksi(pertalite, 5, 55000);
        spbu.transaksi(pertamax, 5, 80000);
        spbu.transaksi(pertamaxTurbo, 5, 100000);
        spbu.transaksi(pertamaxTurbo, 5, 50000);
    }
}

