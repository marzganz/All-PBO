import java.util.Scanner;

class Mahasiswa {
    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    public Mahasiswa(String nim, String nama, double tugas, double uts, double uas) {
        this.nim = nim;
        this.nama = nama;
        setNilaiTugas(tugas);
        setNilaiUTS(uts);
        setNilaiUAS(uas);
    }

    public String getNim(){
        return nim;
    }
    public String getNama() {
        return nama;
    }
    public double getNilaiTugas() {
        return nilaiTugas;
    }
    public double getNilaiUTS() {
        return nilaiUTS;
    }
    public double getNilaiUAS() {
        return nilaiUAS;
    }

    public void setNilaiTugas(double tugas) {
        if (tugas >= 0 && tugas <= 100) {
            nilaiTugas = tugas;
        } else {
            System.out.println("nilai tugas tidak valid");
        }
    }
    public void setNilaiUTS(double uts) {
        if (uts >= 0 && uts <= 100) {
            nilaiUTS = uts;
        } else {
            System.out.println("nilai UTS tidak valid");
        }
    }
    public void setNilaiUAS(double uas) {
        if (uas >= 0 && uas <= 100) {
            nilaiUAS = uas;
        } else {
            System.out.println("nilai UAS tidak valid");
        }
    }

    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
}
