package pertemuan08.person;
import java.util.Scanner;

interface BisaMengajar {
    void mengajar();
}

public class Person {
    String nama;
    int umur;

    Person(String nama, int umur) { this.nama = nama; this.umur = umur; }

    void perkenalkanDiri() {
        System.out.println("Nama : " + nama + ", Umur : " + umur);
    }
}

class Mahasiswa extends Person {
    String nim;
    Mahasiswa(String nama, int umur, String nim) { super(nama, umur); this.nim = nim; }

    @Override void perkenalkanDiri() {
        super.perkenalkanDiri();
        System.out.println("Peran : Mahasiswa, NIM : " + nim);
    }
}

class Guru extends Person implements BisaMengajar {
    String mataPelajaran;
    Guru(String nama, int umur, String mataPelajaran) { super(nama, umur); this.mataPelajaran = mataPelajaran; }

    @Override void perkenalkanDiri() {
        super.perkenalkanDiri();
        System.out.println("Peran : Guru, Mata Pelajaran : " + mataPelajaran);
    }

    @Override public void mengajar() { System.out.println(nama + " mengajar " + mataPelajaran); }
}

class Dokter extends Person {
    String spesialis;
    Dokter(String nama, int umur, String spesialis) { super(nama, umur); this.spesialis = spesialis; }

    @Override void perkenalkanDiri() {
        super.perkenalkanDiri();
        System.out.println("Peran : Dokter, Spesialis : " + spesialis);
    }
}

class MahasiswaPascasarjana extends Mahasiswa {
    String tesis;
    MahasiswaPascasarjana(String nama, int umur, String nim, String tesis) {
        super(nama, umur, nim); this.tesis = tesis;
    }

    @Override void perkenalkanDiri() {
        super.perkenalkanDiri();
        System.out.println("Jenjang : Pascasarjana, Tesis : " + tesis);
    }
}

class Main {
    public static void main(String[] args) {
        Scanner masukan = new Scanner(System.in);
        System.out.println("1. Mahasiswa\n2. Mahasiswa Pascasarjana\n3. Guru\n4. Dokter");
        System.out.print("Pilih jenis person: ");
        int jenis = masukan.nextInt();
        masukan.nextLine();

        System.out.print("Nama : ");
        String nama = masukan.nextLine();
        System.out.print("Umur : ");
        int umur = masukan.nextInt();
        masukan.nextLine();
        System.out.println();

        switch (jenis) {
            case 1:
                System.out.print("NIM : ");
                new Mahasiswa(nama, umur, masukan.nextLine()).perkenalkanDiri();
                break;
            case 2:
                System.out.print("NIM : ");
                String nim = masukan.nextLine();
                System.out.print("Tesis : ");
                new MahasiswaPascasarjana(nama, umur, nim, masukan.nextLine()).perkenalkanDiri();
                break;
            case 3:
                System.out.print("Mata Pelajaran : ");
                Guru g = new Guru(nama, umur, masukan.nextLine());
                g.perkenalkanDiri();
                g.mengajar();
                break;
            case 4:
                System.out.print("Spesialis : ");
                new Dokter(nama, umur, masukan.nextLine()).perkenalkanDiri();
                break;
            default: System.out.println("Pilihan tidak valid.");
        }
        masukan.close();
    }
}