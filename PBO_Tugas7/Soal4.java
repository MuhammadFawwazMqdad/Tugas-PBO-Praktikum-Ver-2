package PBO_Tugas7;

public class Soal4 {
    private String kalimatPembuka;

    public Soal4() {
        this.kalimatPembuka = "Kami putra dan putri Indonesia";
    }

    public void tampilSumpahLanjutan() {
        System.out.println("1. mengaku bertumpah darah yang satu, tanah air Indonesia.");
        System.out.println("2. mengaku berbangsa yang satu, bangsa Indonesia.");
        System.out.println("3. menjunjung bahasa persatuan, bahasa Indonesia.");
    }

    public void tampil() {
        System.out.println("=== TEKS SUMPAH PEMUDA ===");
        System.out.println(kalimatPembuka);
        tampilSumpahLanjutan();
    }
}