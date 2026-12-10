package pertemuan08.employee;

import java.util.Scanner;

class Karyawan {
    String nama;
    int gaji;

    Karyawan(String nama, int gaji) { this.nama = nama; this.gaji = gaji; }

    int totalPendapatan() { return gaji; }

    void tampilkanInfo() {
        System.out.println("Nama             : " + nama);
        System.out.println("Gaji             : " + gaji);
    }
}

class Dosen extends Karyawan {
    int tunjangan;
    Dosen(String nama, int gaji, int tunjangan) { super(nama, gaji); this.tunjangan = tunjangan; }

    @Override int totalPendapatan() { return gaji + tunjangan; }

    @Override void tampilkanInfo() {
        System.out.println("\n== Dosen di UEU ==");
        super.tampilkanInfo();
        System.out.println("Tunjangan        : " + tunjangan);
        System.out.println("Total Pendapatan : " + totalPendapatan());
    }
}

class Staf extends Karyawan {
    int lembur;
    Staf(String nama, int gaji, int lembur) { super(nama, gaji); this.lembur = lembur; }

    @Override int totalPendapatan() { return gaji + lembur; }

    @Override void tampilkanInfo() {
        System.out.println("\n== Staf Administrasi ==");
        super.tampilkanInfo();
        System.out.println("Lembur           : " + lembur);
        System.out.println("Total Pendapatan : " + totalPendapatan());
    }
}

class Manajer extends Karyawan {
    int bonus;
    Manajer(String nama, int gaji, int bonus) { super(nama, gaji); this.bonus = bonus; }

    @Override int totalPendapatan() { return gaji + bonus; }

    @Override void tampilkanInfo() {
        System.out.println("\n== Manajer ==");
        super.tampilkanInfo();
        System.out.println("Bonus            : " + bonus);
        System.out.println("Total Pendapatan : " + totalPendapatan());
    }
}

class Direktur extends Manajer {
    int tunjanganJabatan;
    Direktur(String nama, int gaji, int bonus, int tunjanganJabatan) {
        super(nama, gaji, bonus);
        this.tunjanganJabatan = tunjanganJabatan;
    }

    @Override int totalPendapatan() { return super.totalPendapatan() + tunjanganJabatan; }

    @Override void tampilkanInfo() {
        System.out.println("\n== Direktur (Karyawan > Manajer > Direktur) ==");
        System.out.println("Nama               : " + nama);
        System.out.println("Gaji               : " + gaji);
        System.out.println("Bonus              : " + bonus);
        System.out.println("Tunjangan Jabatan  : " + tunjanganJabatan);
        System.out.println("Total Pendapatan   : " + totalPendapatan());
    }
}

public class DemoKaryawan {
    public static void main(String[] args) {
        Scanner masukan = new Scanner(System.in);
        System.out.println("1. Dosen\n2. Staf\n3. Manajer\n4. Direktur");
        System.out.print("Pilih jenis karyawan: ");
        int jenis = masukan.nextInt();
        masukan.nextLine();

        System.out.print("Nama  : ");
        String nama = masukan.nextLine();
        System.out.print("Gaji  : ");
        int gaji = masukan.nextInt();

        Karyawan k;
        switch (jenis) {
            case 1:
                System.out.print("Tunjangan : ");
                k = new Dosen(nama, gaji, masukan.nextInt());
                break;
            case 2:
                System.out.print("Lembur : ");
                k = new Staf(nama, gaji, masukan.nextInt());
                break;
            case 3:
                System.out.print("Bonus : ");
                k = new Manajer(nama, gaji, masukan.nextInt());
                break;
            case 4:
                System.out.print("Bonus : ");
                int bonus = masukan.nextInt();
                System.out.print("Tunjangan Jabatan : ");
                k = new Direktur(nama, gaji, bonus, masukan.nextInt());
                break;
            default:
                System.out.println("Pilihan tidak valid.");
                masukan.close();
                return;
        }
        k.tampilkanInfo();
        masukan.close();
    }
}