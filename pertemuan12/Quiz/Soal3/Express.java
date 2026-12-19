package pertemuan12.Quiz.Soal3;

public class Express extends Pengiriman {

    public Express() {
        super("Express", 20000, 5000);
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {

        super.hitungBiaya(berat);

        return (berat * tarifPerKg) + biayaTambahan;
    }
}
