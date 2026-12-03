package PBO_Tugas8;

public class DataNilai {
    private double[] kumpulanNilai;

    public DataNilai(double... nilai) {
        this.kumpulanNilai = nilai;
    }

    public HasilRataRata hitungRataRata() {
        double total = 0;
        for (double n : kumpulanNilai) {
            total += n;
        }
        double rata = (kumpulanNilai.length > 0) ? (total / kumpulanNilai.length) : 0;
        return new HasilRataRata(total, kumpulanNilai.length, rata);
    }

    public double[] getKumpulanNilai() {
        return kumpulanNilai;
    }
}