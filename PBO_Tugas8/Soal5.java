package PBO_Tugas8;

public class Soal5 {
    private PersegiPanjang bidangLuar;
    private PersegiPanjang bidangDalam;
    private double luasHitam;

    public void input() {
        bidangLuar = new PersegiPanjang(10, 5);
        bidangDalam = new PersegiPanjang(8, 4);
    }
    public double hitungLuasHitam(PersegiPanjang luar, PersegiPanjang dalam) {
        return luar.hitungLuas() - dalam.hitungLuas();
    }

    public void hitung() {
        luasHitam = hitungLuasHitam(bidangLuar, bidangDalam);
    }

    public void tampil() {
        input();
        hitung();
        System.out.println("[Konsep: Objek sebagai Parameter]");
        System.out.println("Luas Bidang Luar (" + bidangLuar.getPanjang() + " x " + bidangLuar.getLebar() + ")  = " + bidangLuar.hitungLuas());
        System.out.println("Luas Bidang Putih (" + bidangDalam.getPanjang() + " x " + bidangDalam.getLebar() + ") = " + bidangDalam.hitungLuas());
        System.out.println("Luas Bidang Hitam (Luar - Putih) = " + luasHitam);
    }
}