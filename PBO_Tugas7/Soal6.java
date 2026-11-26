package PBO_Tugas7;

public class Soal6 {
    private Dosen dosen;
    private Mahasiswa mahasiswa;
    private Staff staff;

    public void input() {
        dosen = new Dosen("Dr. Broctopus. JR", "08XX67XXX");
        mahasiswa = new Mahasiswa("Muhammad Fawwaz Almiqdad", "55201250XX");
        staff = new Staff("Rian Rain Hujan. JR", "Administrasi Akademik & Lab");
    }

    public void tampil() {
        input();
        System.out.println("[Hubungan Antar Kelas]");
        System.out.println("Hubungan yang terjalin adalah Inheritance (Pewarisan / 'is-a').");
        System.out.println("Civitas adalah superclass, sedangkan Dosen, Mahasiswa, dan Staff adalah subclass.\n");

        System.out.println("=== DATA CIVITAS AKADEMIKA FAKULTAS TEKNIK ===");
        dosen.tampilInfo();
        System.out.println("---------------------------------------------");
        mahasiswa.tampilInfo();
        System.out.println("---------------------------------------------");
        staff.tampilInfo();
    }
}