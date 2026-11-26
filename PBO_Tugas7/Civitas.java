package PBO_Tugas7;

public class Civitas {
    protected String nama;
    protected String status;
    protected String fakultas = "Fakultas Teknik";

    public Civitas(String nama, String status) {
        this.nama = nama;
        this.status = status;
    }

    public void tampilInfo() {
        System.out.println("Nama     : " + nama);
        System.out.println("Status   : " + status + " (" + fakultas + ")");
    }
}