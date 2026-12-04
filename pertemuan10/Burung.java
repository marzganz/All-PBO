package pertemuan10;

public class Burung extends Hewan {

    public Burung(String nama) {
        super(nama);
    }

    @Override
    protected void bergerak() {
        System.out.println(nama + " sedang terbang.");
    }

    @Override
    protected void bersuara() {
        System.out.println(nama + " sedang berkicau.");
    }

    @Override
    protected void berkembangBiak() {
        System.out.println(nama + " berkembang biak dengan bertelur.");
    }
}