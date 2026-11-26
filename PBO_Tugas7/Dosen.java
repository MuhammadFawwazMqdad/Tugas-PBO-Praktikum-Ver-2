package PBO_Tugas7;

public class Dosen extends Civitas {
    private String nidn;

    public Dosen(String nama, String nidn) {
        super(nama, "Dosen");
        this.nidn = nidn;
    }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("NIDN     : " + nidn);
    }
}