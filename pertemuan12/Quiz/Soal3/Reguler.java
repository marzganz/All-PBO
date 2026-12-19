package pertemuan12.Quiz.Soal3;

public class Reguler extends Pengiriman {

    public Reguler() {
        super("Reguler", 10000, 0);
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {

        super.hitungBiaya(berat);

        return (berat * tarifPerKg) + biayaTambahan;
    }
}
