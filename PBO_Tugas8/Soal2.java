package PBO_Tugas8;

import java.util.Scanner;

public class Soal2 {
    private double basis;
    private int pangkat;
    private double hasil;
    private Scanner sc = new Scanner(System.in);

    public void input() {
        System.out.print("Masukkan bilangan pokok (basis) : ");
        basis = sc.nextDouble();
        System.out.print("Masukkan nilai pangkat          : ");
        pangkat = sc.nextInt();
    }

    public double hitungPangkat(double b, int p) {
        double res = 1;
        int eksponen = Math.abs(p);
        for (int i = 0; i < eksponen; i++) {
            res *= b;
        }
        return (p < 0) ? (1.0 / res) : res;
    }

    public void hitung() {
        hasil = hitungPangkat(basis, pangkat);
    }

    public void tampil() {
        input();
        hitung();
        System.out.println("Hasil " + basis + "^" + pangkat + " = " + hasil);
    }
}