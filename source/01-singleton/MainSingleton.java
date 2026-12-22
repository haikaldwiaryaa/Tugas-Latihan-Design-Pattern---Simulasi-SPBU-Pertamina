class PersediaanBBM {
    private static final PersediaanBBM instance = new PersediaanBBM();
    private int stokPertalite;
    private int stokPertamax;
    private int stokPertamaxTurbo;

    private PersediaanBBM() {
        stokPertalite = 100;
        stokPertamax = 120;
        stokPertamaxTurbo = 80;
    }

    public static PersediaanBBM getInstance() {
        return instance;
    }

    public int getStok(String jenis) {
        if ("Pertalite".equals(jenis)) {
            return stokPertalite;
        } else if ("Pertamax".equals(jenis)) {
            return stokPertamax;
        } else if ("Pertamax Turbo".equals(jenis)) {
            return stokPertamaxTurbo;
        }
        return 0;
    }

    public boolean kurangiStok(String jenis, int liter) {
        if (liter <= 0 || liter > getStok(jenis)) {
            return false;
        }

        if ("Pertalite".equals(jenis)) {
            stokPertalite = stokPertalite - liter;
        } else if ("Pertamax".equals(jenis)) {
            stokPertamax = stokPertamax - liter;
        } else if ("Pertamax Turbo".equals(jenis)) {
            stokPertamaxTurbo = stokPertamaxTurbo - liter;
        } else {
            return false;
        }
        return true;
    }
}

public class MainSingleton {
    public static void main(String[] args) {
        PersediaanBBM stokPetugas = PersediaanBBM.getInstance();
        PersediaanBBM stokKasir = PersediaanBBM.getInstance();

        System.out.println("Objek sama: " + (stokPetugas == stokKasir));
        System.out.println("Isi Pertalite 20 liter: "
                + stokPetugas.kurangiStok("Pertalite", 20));
        System.out.println("Stok Pertalite: "
                + stokKasir.getStok("Pertalite") + " liter");
        System.out.println("Stok Pertamax: "
                + stokKasir.getStok("Pertamax") + " liter");
        System.out.println("Stok Pertamax Turbo: "
                + stokKasir.getStok("Pertamax Turbo") + " liter");
    }
}

