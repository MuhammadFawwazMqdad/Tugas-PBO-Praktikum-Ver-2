package PBO_Tugas7;

import java.util.Scanner;

public class Soal2 {
    private double panjang, lebar, keliling;
    private Scanner sc = new Scanner(System.in);

    public void input() {
        System.out.print("Masukkan panjang : ");
        panjang = sc.nextDouble();
        System.out.print("Masukkan lebar   : ");
        lebar = sc.nextDouble();
    }

    public double hitungKeliling(double p, double l) {
        return 2 * (p + l);
    }

    public void hitung() {
        keliling = hitungKeliling(panjang, lebar);
    }

    public void tampil() {
        input();
        hitung();
        System.out.println("Keliling Persegi Panjang = " + keliling);
    }
}