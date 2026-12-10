package pertemuan08.fruits;
import java.util.Scanner;

class Buah {
    String nama, warna;
    double hargaPerKg;

    Buah(String nama, String warna, double hargaPerKg) {
        this.nama = nama; this.warna = warna; this.hargaPerKg = hargaPerKg;
    }

    void tampilkanInfo() {
        System.out.println("Buah : " + nama + " | Warna : " + warna + " | Harga/kg : " + hargaPerKg);
    }
}

class Jeruk extends Buah {
    String rasa;
    Jeruk(String nama, String warna, double harga, String rasa) {
        super(nama, warna, harga); this.rasa = rasa;
    }
    @Override void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jenis : Jeruk | Rasa : " + rasa + " | Kaya Vitamin C");
    }
}

class Beri extends Buah {
    int biji;
    Beri(String nama, String warna, double harga, int biji) {
        super(nama, warna, harga); this.biji = biji;
    }
    @Override void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jenis : Beri | Biji : " + biji);
    }
}

class Tropis extends Buah {
    String asal;
    Tropis(String nama, String warna, double harga, String asal) {
        super(nama, warna, harga); this.asal = asal;
    }
    @Override void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jenis : Tropis | Asal : " + asal);
    }
}

class JerukManis extends Jeruk {
    JerukManis(double harga) { super("Jeruk Manis", "Oranye", harga, "Manis-asam"); }
    void kegunaan() { System.out.println("Guna  : Jus jeruk"); }
}

class Lemon extends Jeruk {
    Lemon(double harga) { super("Lemon", "Kuning", harga, "Asam"); }
    void kegunaan() { System.out.println("Guna  : Air lemon"); }
}

public class DemoBuah {
    public static void main(String[] args) {
        Scanner masukan = new Scanner(System.in);
        System.out.println("1. Jeruk Manis\n2. Lemon\n3. Beri\n4. Tropis");
        System.out.print("Pilih jenis buah: ");
        int jenis = masukan.nextInt();
        masukan.nextLine();

        System.out.print("Harga per kg : ");
        double harga = masukan.nextDouble();
        masukan.nextLine();
        System.out.println();

        switch (jenis) {
            case 1: JerukManis jm = new JerukManis(harga); jm.tampilkanInfo(); jm.kegunaan(); break;
            case 2: Lemon lm = new Lemon(harga); lm.tampilkanInfo(); lm.kegunaan(); break;
            case 3:
                System.out.print("Nama beri : ");
                String namaBeri = masukan.nextLine();
                System.out.print("Warna : ");
                String warnaBeri = masukan.nextLine();
                System.out.print("Biji : ");
                new Beri(namaBeri, warnaBeri, harga, masukan.nextInt()).tampilkanInfo();
                break;
            case 4:
                System.out.print("Nama buah : ");
                String namaTropis = masukan.nextLine();
                System.out.print("Warna : ");
                String warnaTropis = masukan.nextLine();
                System.out.print("Asal : ");
                new Tropis(namaTropis, warnaTropis, harga, masukan.nextLine()).tampilkanInfo();
                break;
            default: System.out.println("Pilihan tidak valid.");
        }
        masukan.close();
    }
}