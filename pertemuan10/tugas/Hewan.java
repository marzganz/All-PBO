package pertemuan10.tugas;

public class Hewan {

    private String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }
    public String getNama() {
        return nama;
    }

    protected void bergerak() {
        System.out.println(nama + " sedang bergerak.");
    }

    protected void bersuara() {
        System.out.println(nama + " mengeluarkan suara.");
    }

    protected void berkembangBiak() {
        System.out.println(nama + " sedang berkembang biak.");
    }
}