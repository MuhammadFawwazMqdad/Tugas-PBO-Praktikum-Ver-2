package PBO_Tugas8;

import java.util.Scanner;

public class Soal6 {
    private DataNilai dataNilai;
    private HasilRataRata hasilObjek;
    private Scanner sc = new Scanner(System.in);

    public void input() {
        System.out.print("Masukkan jumlah data nilai: ");
        int n = sc.nextInt();
        double[] arr = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nilai ke-" + (i + 1) + ": ");
            arr[i] = sc.nextDouble();
        }
        dataNilai = new DataNilai(arr);
    }

    public void hitung() {
        hasilObjek = dataNilai.hitungRataRata();
    }

    public void tampil() {
        input();
        hitung();
        System.out.println("\n[Konsep: Nilai via Constructor & Objek sebagai Nilai Kembali]");
        hasilObjek.tampilHasil();
    }
}