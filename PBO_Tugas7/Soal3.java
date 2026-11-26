package PBO_Tugas7;

import java.util.Scanner;

public class Soal3 {
    private int bulan, tanggal, hasilAkhir;
    private Scanner sc = new Scanner(System.in);

    public void input() {
        System.out.print("Masukkan bulan lahir (1-12)  : ");
        bulan = sc.nextInt();
        System.out.print("Masukkan tanggal lahir (1-31): ");
        tanggal = sc.nextInt();
    }
    public int hitungTrik(int bln, int tgl) {
        int langkah1 = (bln * 5) + 6;
        int langkah2 = (langkah1 * 4) + 9;
        int langkah3 = (langkah2 * 5) + tgl;
        return langkah3 - 165;
    }

    public void hitung() {
        hasilAkhir = hitungTrik(bulan, tanggal);
    }

    public void tampil() {
        input();
        hitung();
        System.out.println("Rumus Trik   : (((bulan * 5 + 6) * 4 + 9) * 5 + tanggal) - 165");
        System.out.println("Hasil Akhir  : " + hasilAkhir + " (Digit bulan & tanggal lahir)");
    }
}