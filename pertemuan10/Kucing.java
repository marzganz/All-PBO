package pertemuan10;

public class Kucing extends Hewan {

    public Kucing(String nama) {
        super(nama);
    }

    @Override
    protected void bergerak() {
        System.out.println(nama + " sedang berjalan.");
    }

    @Override
    protected void bersuara() {
        System.out.println(nama + " sedang mengeong.");
    }

    @Override
    protected void berkembangBiak() {
        System.out.println(nama + " berkembang biak dengan melahirkan.");
    }
}