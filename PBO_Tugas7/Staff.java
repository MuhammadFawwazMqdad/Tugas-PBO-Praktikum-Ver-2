package PBO_Tugas7;

public class Staff extends Civitas {
    private String bagian;

    public Staff(String nama, String bagian) {
        super(nama, "Staff");
        this.bagian = bagian;
    }

    @Override
    public void tampilInfo() {
        super.tampilInfo();
        System.out.println("Bagian   : " + bagian);
    }
}