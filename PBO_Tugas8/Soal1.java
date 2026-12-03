package PBO_Tugas8;

import java.util.Scanner;

public class Soal1 {
    private int angka;
    private long hasil;
    private Scanner sc = new Scanner(System.in);

    public void input() {
        System.out.print("Masukkan bilangan bulat (>= 0): ");
        angka = sc.nextInt();
    }

    public long hitungFaktorial(int n) {
        long fak = 1;
        for (int i = 1; i <= n; i++) {
            fak *= i;
        }
        return fak;
    }

    public void hitung() {
        hasil = hitungFaktorial(angka);
    }

    public void tampil() {
        input();
        if (angka < 0) {
            System.out.println("Faktorial tidak terdefinisi untuk bilangan negatif.");
            return;
        }
        hitung();
        System.out.println("Hasil " + angka + "! = " + hasil);
    }
}