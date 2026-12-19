package pertemuan12.Quiz.Soal2;

public class Kendaraan {

    protected String jenisKendaraan;
    protected int tarifPerJam;

    public Kendaraan(String jenisKendaraan, int tarifPerJam) {
        this.jenisKendaraan = jenisKendaraan;
        this.tarifPerJam = tarifPerJam;
    }

    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }

    public String getJenisKendaraan() {
        return jenisKendaraan;
    }

    public int getTarifPerJam() {
        return tarifPerJam;
    }
}

