package pertemuan11.projectexception;

// PERTEMUAN 8-9 - INHERITANCE
public class IkanAirLaut extends Ikan {

    public IkanAirLaut(String nama, int harga, int stok) {
        super(nama, harga, stok);
    }

    @Override
    public int getJenis() {
        return 2;
    }

    // PERTEMUAN 10 - POLYMORPHISM
    @Override
    public void tampilkanInformasi() {
        super.tampilkanInformasi();
    }
}
