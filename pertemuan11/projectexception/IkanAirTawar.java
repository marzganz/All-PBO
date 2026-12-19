package pertemuan11.projectexception;

// PERTEMUAN 8-9 - INHERITANCE
public class IkanAirTawar extends Ikan {

    public IkanAirTawar(String nama, int harga, int stok) {
        super(nama, harga, stok);
    }

    @Override
    public int getJenis() {
        return 1;
    }

    // PERTEMUAN 10 - POLYMORPHISM
    @Override
    public void tampilkanInformasi() {
        super.tampilkanInformasi();
    }
}
