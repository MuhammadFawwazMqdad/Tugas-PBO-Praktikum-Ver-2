package PBO_Tugas7;

import java.util.Scanner;

public class Soal7 {
    private String nama;
    private String npm;
    private String kelas;
    private Scanner sc = new Scanner(System.in);
    
    public void setData(String nama, String npm, String kelas) {
        this.nama = nama;
        this.npm = npm;
        this.kelas = kelas;
    }

    public void input() {
        System.out.print("Masukkan Nama  : ");
        String inNama = sc.nextLine();
        System.out.print("Masukkan NPM   : ");
        String inNpm = sc.nextLine();
        System.out.print("Masukkan Kelas : ");
        String inKelas = sc.nextLine();

        setData(inNama, inNpm, inKelas);
    }

    public void tampil() {
        input();
        System.out.println("\n=== DATA MAHASISWA ===");
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
        System.out.println("(Keyword 'this' merujuk langsung pada atribut milik objek saat ini)");
    }
}