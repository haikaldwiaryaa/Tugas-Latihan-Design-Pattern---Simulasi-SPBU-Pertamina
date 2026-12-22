interface StrategiPengisian {
    double hitungLiter(double jumlah, int harga);

    String namaMode();
}

class PengisianNominal implements StrategiPengisian {
    @Override
    public double hitungLiter(double jumlah, int harga) {
        return jumlah / harga;
    }

    @Override
    public String namaMode() {
        return "Nominal rupiah";
    }
}

class PengisianLiter implements StrategiPengisian {
    @Override
    public double hitungLiter(double jumlah, int harga) {
        return jumlah;
    }

    @Override
    public String namaMode() {
        return "Jumlah liter";
    }
}

class MesinPengisian {
    private StrategiPengisian strategi;

    public MesinPengisian(StrategiPengisian strategi) {
        this.strategi = strategi;
    }

    public void setStrategi(StrategiPengisian strategi) {
        this.strategi = strategi;
    }

    public void isi(String jenis, int harga, double jumlah) {
        if (harga <= 0 || jumlah <= 0) {
            System.out.println("Harga dan jumlah pengisian harus positif.");
            return;
        }

        double liter = strategi.hitungLiter(jumlah, harga);
        double total = liter * harga;
        System.out.println("Mode: " + strategi.namaMode());
        System.out.println(jenis + " | " + liter + " liter | Total Rp" + total);
    }
}

public class MainStrategy {
    public static void main(String[] args) {
        int hargaPertamax = 15950;
        MesinPengisian mesin = new MesinPengisian(new PengisianNominal());

        System.out.println("Nominal diminta: Rp79750");
        mesin.isi("Pertamax", hargaPertamax, 79750);

        mesin.setStrategi(new PengisianLiter());
        System.out.println();
        System.out.println("Volume diminta: 3,5 liter");
        mesin.isi("Pertamax", hargaPertamax, 3.5);
    }
}

