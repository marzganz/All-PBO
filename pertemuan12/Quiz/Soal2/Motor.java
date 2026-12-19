package pertemuan12.Quiz.Soal2;

public class Motor extends Kendaraan {

    public Motor() {
        super("Motor", 2000);
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }
}
