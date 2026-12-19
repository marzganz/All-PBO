package pertemuan10.tugas;

public class Anjing extends Hewan {

    public Anjing(String nama) {
        super(nama);
    }

    @Override
    protected void bergerak() {
        System.out.println(getNama() + " sedang berlari.");
    }

    @Override
    protected void bersuara() {
        System.out.println(getNama() + " sedang menggonggong.");
    }

    @Override
    protected void berkembangBiak() {
        System.out.println(getNama() + " berkembang biak dengan melahirkan.");
    }
}