package PBO_Tugas7;

class Mobil {
    String merk;
    int tahun;

    Mobil(String merk, int tahun) {
        this.merk = merk;
        this.tahun = tahun;
    }

    void infoObjek() {
        System.out.println("Objek Terbentuk -> Merk: " + merk + " | Tahun: " + tahun);
    }
}

public class Soal1 {
    private Mobil mobilContoh;

    public void input() {
        mobilContoh = new Mobil("Honda Civic", 2024);
    }

    public void tampil() {
        System.out.println("[Penjelasan Mekanisme Kelas -> Objek (Instansiasi)]");
        System.out.println("1. Deklarasi   : Membuat variabel referensi bertipe kelas (Mobil m;).");
        System.out.println("2. Instansiasi : Keyword 'new' mengalokasikan memori objek di Heap.");
        System.out.println("3. Inisialisasi: Konstruktor dipanggil untuk mengisi nilai awal atribut.\n");

        System.out.println("[Contoh Hasil Program]");
        input();
        mobilContoh.infoObjek();
    }
}