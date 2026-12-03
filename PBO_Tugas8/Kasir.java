package PBO_Tugas8;

public class Kasir {
    private double hargaBarang;
    private int jumlahBarang;
    private double diskon;

    public Kasir(double hargaBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = 1;
        this.diskon = 0;
    }

    public Kasir(double hargaBarang, int jumlahBarang) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = 0;
    }

    public Kasir(double hargaBarang, int jumlahBarang, double diskon) {
        this.hargaBarang = hargaBarang;
        this.jumlahBarang = jumlahBarang;
        this.diskon = diskon;
    }

    public double hitungTotal() {
        double subtotal = hargaBarang * jumlahBarang;
        double potongan = subtotal * (diskon / 100.0);
        return subtotal - potongan;
    }

    public void cetakStruk(String keterangan) {
        System.out.println("[" + keterangan + "]");
        System.out.println("Harga Barang  : Rp " + hargaBarang);
        System.out.println("Jumlah Barang : " + jumlahBarang);
        System.out.println("Diskon        : " + diskon + "%");
        System.out.println("Total Bayar   : Rp " + hitungTotal());
        System.out.println("----------------------------------------------------");
    }
}