package PBO_Tugas8;

public class Soal7 {
    private BarisanAngka barisan;

    public void input() {
        barisan = new BarisanAngka(5);
    }
    public void isiBarisan(BarisanAngka ref) {
        int angka = 6;
        for (int i = 0; i < ref.deret.length; i++) {
            ref.deret[i] = angka;
            angka *= 2;
        }
    }

    public void hitung() {
        isiBarisan(barisan);
    }

    public void tampil() {
        input();
        hitung();
        System.out.println("[Konsep: Pass-by-Reference melalui Referensi Objek]");
        System.out.print("Barisan Angka : {");
        for (int i = 0; i < barisan.deret.length; i++) {
            System.out.print(barisan.deret[i]);
            if (i < barisan.deret.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }
}