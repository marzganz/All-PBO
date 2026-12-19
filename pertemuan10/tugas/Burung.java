package pertemuan10.tugas;

public class Burung extends Hewan {

    public Burung(String nama) {
        super(nama);
    }

    @Override
    protected void bergerak() {
        System.out.println(getNama() + " sedang terbang.");
    }

    @Override
    protected void bersuara() {
        System.out.println(getNama() + " sedang berkicau.");
    }

    @Override
    protected void berkembangBiak() {
        System.out.println(getNama() + " berkembang biak dengan bertelur.");
    }
}