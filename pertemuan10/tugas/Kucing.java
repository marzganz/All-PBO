package pertemuan10.tugas;

public class Kucing extends Hewan {

    public Kucing(String nama) {
        super(nama);
    }

    @Override
    protected void bergerak() {
        System.out.println(getNama() + " sedang berjalan.");
    }

    @Override
    protected void bersuara() {
        System.out.println(getNama() + " sedang mengeong.");
    }

    @Override
    protected void berkembangBiak() {
        System.out.println(getNama() + " berkembang biak dengan melahirkan.");
    }
}