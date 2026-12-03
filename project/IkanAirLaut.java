// PERTEMUAN 8-9 - INHERITANCE
public class IkanAirLaut extends Ikan {

    public IkanAirLaut(String nama, int harga, int stok) {
        super(nama, harga, stok);
    }

    @Override
    public String getJenis() {
        return "Air Laut";
    }
}