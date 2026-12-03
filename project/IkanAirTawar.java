// PERTEMUAN 8-9 - INHERITANCE
public class IkanAirTawar extends Ikan {

    public IkanAirTawar(String nama, int harga, int stok) {
        super(nama, harga, stok);
    }

    @Override
    public String getJenis() {
        return "Air Tawar";
    }
}