package PBO_Tugas7;

import java.util.Scanner;

public class Soal5 {
    private int angka;
    private long hasil;
    private Scanner sc = new Scanner(System.in);

    public void input() {
        System.out.print("Masukkan bilangan bulat positif: ");
        angka = sc.nextInt();
    }
    public long faktorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * faktorial(n - 1);
    }
    public void hitung() {
        hasil = faktorial(angka);
    }

    public void tampil() {
        input();
        hitung();
        System.out.println("Penjelasan : Method faktorial(n) memanggil dirinya sendiri hingga n <= 1.");
        System.out.println("Hasil " + angka + "!   = " + hasil);
    }
}