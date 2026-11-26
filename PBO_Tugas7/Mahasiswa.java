package PBO_Tugas7;

public class Mahasiswa extends Civitas {
    private String npm;

    public Mahasiswa(String nama, String npm) {
        super(nama, "Mahasiswa");
        this.npm = npm;
    }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("NPM      : " + npm);
    }
}