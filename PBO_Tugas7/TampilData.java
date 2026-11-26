package PBO_Tugas7;

import java.util.Scanner;

public class TampilData {
    private int pilihan;
    private Scanner sc = new Scanner(System.in);

    public void input() {
        System.out.println("\n=============================================");
        System.out.println("   PRAKTIKUM PBO - KELAS DAN OBJEK");
        System.out.println("=============================================");
        System.out.println("1. Mekanisme Kelas Menjadi Objek");
        System.out.println("2. Keliling Persegi Panjang (Method)");
        System.out.println("3. Trik Tebak Bulan & Tanggal Lahir");
        System.out.println("4. Teks Sumpah Pemuda (Konstruktor & Method)");
        System.out.println("5. Method Rekursif (Faktorial)");
        System.out.println("6. Civitas Akademika FT (Inheritance)");
        System.out.println("7. Input Data Mahasiswa (Kata Kunci this)");
        System.out.println("0. Keluar");
        System.out.print("Pilih nomor soal [0-7]: ");
        pilihan = sc.nextInt();
    }

    public void tampil() {
        do {
            input();
            System.out.println("---------------------------------------------");
            switch (pilihan) {
                case 1 -> new Soal1().tampil();
                case 2 -> new Soal2().tampil();
                case 3 -> new Soal3().tampil();
                case 4 -> new Soal4().tampil();
                case 5 -> new Soal5().tampil();
                case 6 -> new Soal6().tampil();
                case 7 -> new Soal7().tampil();
                case 0 -> System.out.println("Program selesai. Terima kasih!");
                default -> System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);
    }
}