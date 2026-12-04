package pertemuan10;

public class Anjing extends Hewan {

    public Anjing(String nama) {
        super(nama);
    }

    @Override
    protected void bergerak() {
        System.out.println(nama + " sedang berlari.");
    }

    @Override
    protected void bersuara() {
        System.out.println(nama + " sedang menggonggong.");
    }

    @Override
    protected void berkembangBiak() {
        System.out.println(nama + " berkembang biak dengan melahirkan.");
    }
}