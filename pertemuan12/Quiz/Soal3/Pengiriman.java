package pertemuan12.Quiz.Soal3;

public class Pengiriman {

    protected String namaLayanan;
    protected int tarifPerKg;
    protected int biayaTambahan;

    public Pengiriman(String namaLayanan, int tarifPerKg,
                      int biayaTambahan) {
        this.namaLayanan = namaLayanan;
        this.tarifPerKg = tarifPerKg;
        this.biayaTambahan = biayaTambahan;
    }

    public int hitungBiaya(int berat) throws Exception {

        if (berat < 1) {
            throw new Exception("Berat barang minimal 1 kg.");
        }

        if (berat > 50) {
            throw new Exception(
                "Berat barang tidak boleh lebih dari 50 kg."
            );
        }

        return (berat * tarifPerKg) + biayaTambahan;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public int getTarifPerKg() {
        return tarifPerKg;
    }

    public int getBiayaTambahan() {
        return biayaTambahan;
    }
}
