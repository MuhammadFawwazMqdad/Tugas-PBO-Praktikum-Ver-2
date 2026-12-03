package PBO_Tugas8;

import java.util.Scanner;

public class TampilData {
    private int pilihan;
    private Scanner sc = new Scanner(System.in);

    public void input() {
        System.out.println("\n====================================================");
        System.out.println("   PRAKTIKUM PBO - KELAS DAN OBJEK LANJUTAN");
        System.out.println("====================================================");
        System.out.println("1. Menentukan Nilai Faktorial");
        System.out.println("2. Menentukan Nilai Berpangkat");
        System.out.println("3. Konversi Bilangan Bulat ke Biner");
        System.out.println("4. Program Kasir (Overload Constructor)");
        System.out.println("5. Luas Bidang Hitam (Objek sebagai Parameter)");
        System.out.println("6. Hitung Rata-Rata (Objek sebagai Nilai Kembali)");
        System.out.println("7. Barisan Angka {6, 12, 24, 48, 96} (Pass-by-Reference)");
        System.out.println("0. Keluar");
        System.out.print("Pilih nomor soal [0-7]: ");
        pilihan = sc.nextInt();
    }

    public void tampil() {
        do {
            input();
            System.out.println("----------------------------------------------------");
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