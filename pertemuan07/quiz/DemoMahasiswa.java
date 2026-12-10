package pertemuan07.quiz;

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

    public String getNim() {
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
            System.out.println("Nilai tugas tidak valid");
        }
    }

    public void setNilaiUTS(double uts) {
        if (uts >= 0 && uts <= 100) {
            nilaiUTS = uts;
        } else {
            System.out.println("Nilai UTS tidak valid");
        }
    }

    public void setNilaiUAS(double uas) {
        if (uas >= 0 && uas <= 100) {
            nilaiUAS = uas;
        } else {
            System.out.println("Nilai UAS tidak valid");
        }
    }

    // Menghitung nilai akhir
    public double hitungNilaiAkhir() {
        return (nilaiTugas + nilaiUTS + nilaiUAS) / 3;
    }

    // Menentukan status kelulusan
    public String tentukanStatus() {
        if (hitungNilaiAkhir() >= 60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
}

public class DemoMahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan NIM: ");
        String nim = input.nextLine();

        System.out.print("Masukkan Nama: ");
        String nama = input.nextLine();

        System.out.print("Masukkan Nilai Tugas: ");
        double tugas = input.nextDouble();

        System.out.print("Masukkan Nilai UTS: ");
        double uts = input.nextDouble();

        System.out.print("Masukkan Nilai UAS: ");
        double uas = input.nextDouble();

        Mahasiswa mhs = new Mahasiswa(nim, nama, tugas, uts, uas);

        System.out.println("\n=== DATA MAHASISWA ===");
        System.out.println("NIM          : " + mhs.getNim());
        System.out.println("Nama         : " + mhs.getNama());
        System.out.println("Nilai Tugas  : " + mhs.getNilaiTugas());
        System.out.println("Nilai UTS    : " + mhs.getNilaiUTS());
        System.out.println("Nilai UAS    : " + mhs.getNilaiUAS());
        System.out.println("Nilai Akhir  : " + mhs.hitungNilaiAkhir());
        System.out.println("Status       : " + mhs.tentukanStatus());

        input.close();
    }
}
