class BBM {
    private String nama;
    private int hargaPerLiter;

    public BBM(String nama, int hargaPerLiter) {
        this.nama = nama;
        this.hargaPerLiter = hargaPerLiter;
    }

    public String getNama() {
        return nama;
    }

    public int getHargaPerLiter() {
        return hargaPerLiter;
    }
}

abstract class PembuatBBM {
    public abstract BBM buatBBM();
}

class PembuatPertalite extends PembuatBBM {
    @Override
    public BBM buatBBM() {
        return new BBM("Pertalite", 10000);
    }
}

class PembuatPertamax extends PembuatBBM {
    @Override
    public BBM buatBBM() {
        return new BBM("Pertamax", 12000);
    }
}

class PembuatPertamaxTurbo extends PembuatBBM {
    @Override
    public BBM buatBBM() {
        return new BBM("Pertamax Turbo", 14000);
    }
}

public class MainFactoryMethod {
    public static void main(String[] args) {
        PembuatBBM pembuat = new PembuatPertalite();
        BBM pertalite = pembuat.buatBBM();

        pembuat = new PembuatPertamax();
        BBM pertamax = pembuat.buatBBM();

        pembuat = new PembuatPertamaxTurbo();
        BBM pertamaxTurbo = pembuat.buatBBM();

        System.out.println(pertalite.getNama() + ": Rp"
                + pertalite.getHargaPerLiter() + " per liter");
        System.out.println(pertamax.getNama() + ": Rp"
                + pertamax.getHargaPerLiter() + " per liter");
        System.out.println(pertamaxTurbo.getNama() + ": Rp"
                + pertamaxTurbo.getHargaPerLiter() + " per liter");
    }
}

