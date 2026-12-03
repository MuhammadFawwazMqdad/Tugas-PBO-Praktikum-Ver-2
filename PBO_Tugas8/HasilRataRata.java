package PBO_Tugas8;

public class HasilRataRata {
    private double total;
    private int banyakData;
    private double rataRata;

    public HasilRataRata(double total, int banyakData, double rataRata) {
        this.total = total;
        this.banyakData = banyakData;
        this.rataRata = rataRata;
    }

    public void tampilHasil() {
        System.out.println("Banyak Data : " + banyakData);
        System.out.println("Total Nilai : " + total);
        System.out.println("Rata-Rata   : " + rataRata);
    }
}