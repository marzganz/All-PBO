package pertemuan10;

public class Hewan {

    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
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