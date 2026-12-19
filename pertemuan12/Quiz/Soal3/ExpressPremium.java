package pertemuan12.Quiz.Soal3;

public class ExpressPremium extends Express {

    public ExpressPremium() {
        super();

        namaLayanan = "Express Premium";
        biayaTambahan = 15000;
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {

        // BIAYA EXPRESS DITAMBAH RP10.000
        return super.hitungBiaya(berat) + 10000;
    }
}
