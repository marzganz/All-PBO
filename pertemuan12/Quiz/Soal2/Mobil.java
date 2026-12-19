package pertemuan12.Quiz.Soal2;

public class Mobil extends Kendaraan {

    public Mobil() {
        super("Mobil", 5000);
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }
}
