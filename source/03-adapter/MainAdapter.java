interface Pembayaran {
    boolean bayar(int rupiah);
}

class LayananDompetDigital {
    private int saldoRupiah;

    public LayananDompetDigital(int saldoRupiah) {
        this.saldoRupiah = saldoRupiah;
    }

    public String prosesPembayaran(int rupiah) {
        if (rupiah <= 0) {
            return "NOMINAL_TIDAK_VALID";
        }

        if (rupiah > saldoRupiah) {
            return "SALDO_KURANG";
        }

        saldoRupiah = saldoRupiah - rupiah;
        System.out.println("Sisa saldo: Rp" + saldoRupiah);
        return "BERHASIL";
    }
}

class AdaptorPembayaran implements Pembayaran {
    private LayananDompetDigital layanan;

    public AdaptorPembayaran(LayananDompetDigital layanan) {
        this.layanan = layanan;
    }

    @Override
    public boolean bayar(int rupiah) {
        String status = layanan.prosesPembayaran(rupiah);
        System.out.println("Status layanan: " + status);
        return "BERHASIL".equals(status);
    }
}

public class MainAdapter {
    public static void main(String[] args) {
        LayananDompetDigital dompet = new LayananDompetDigital(80000);
        Pembayaran kasir = new AdaptorPembayaran(dompet);

        System.out.println("Saldo awal: Rp80000");
        System.out.println("Pembayaran pertama: Rp60000");
        boolean pembayaranPertama = kasir.bayar(60000);
        System.out.println("Hasil kasir: " + pembayaranPertama);

        System.out.println();
        System.out.println("Pembayaran kedua: Rp30000");
        boolean pembayaranKedua = kasir.bayar(30000);
        System.out.println("Hasil kasir: " + pembayaranKedua);
    }
}

