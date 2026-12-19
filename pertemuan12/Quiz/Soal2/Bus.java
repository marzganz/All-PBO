package pertemuan12.Quiz.Soal2;

public class Bus extends Kendaraan {

    public Bus() {
        super("Bus", 10000);
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }
}
