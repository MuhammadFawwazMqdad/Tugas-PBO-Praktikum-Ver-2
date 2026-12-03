package PBO_Tugas8;

import java.util.Scanner;

public class Soal3 {
    private int desimal;
    private String biner;
    private Scanner sc = new Scanner(System.in);

    public void input() {
        System.out.print("Masukkan bilangan bulat desimal: ");
        desimal = sc.nextInt();
    }

    public String konversiBiner(int n) {
        if (n == 0) return "0";
        boolean negatif = n < 0;
        int temp = Math.abs(n);
        String hasil = "";

        while (temp > 0) {
            hasil = (temp % 2) + hasil;
            temp /= 2;
        }
        return negatif ? "-" + hasil : hasil;
    }

    public void hitung() {
        biner = konversiBiner(desimal);
    }

    public void tampil() {
        input();
        hitung();
        System.out.println("Bilangan Desimal : " + desimal);
        System.out.println("Bilangan Biner   : " + biner);
    }
}