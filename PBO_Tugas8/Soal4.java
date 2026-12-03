package PBO_Tugas8;

import java.util.Scanner;

public class Soal4 {
    private double harga;
    private int jumlah;
    private double diskon;
    private Kasir kasir1, kasir2, kasir3;
    private Scanner sc = new Scanner(System.in);

    public void input() {
        System.out.print("Masukkan harga barang   : ");
        harga = sc.nextDouble();
        System.out.print("Masukkan jumlah barang  : ");
        jumlah = sc.nextInt();
        System.out.print("Masukkan diskon (%)     : ");
        diskon = sc.nextDouble();
    }

    public void hitung() {
        kasir1 = new Kasir(harga);
        kasir2 = new Kasir(harga, jumlah);
        kasir3 = new Kasir(harga, jumlah, diskon);
    }

    public void tampil() {
        input();
        hitung();
        System.out.println("\n=== HASIL OVERLOAD CONSTRUCTOR KASIR ===");
        kasir1.cetakStruk("1. Hanya Harga Barang");
        kasir2.cetakStruk("2. Harga + Jumlah Barang");
        kasir3.cetakStruk("3. Lengkap (Harga + Jumlah + Diskon)");
    }
}