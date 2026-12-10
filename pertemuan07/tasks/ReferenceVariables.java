package pertemuan07.tasks;

class Ikan {
    String nama;
    int harga;

    Ikan(String nama, int harga) {
        this.nama = nama;
        this.harga = harga;
    }
}

public class ReferenceVariables {

    public static void main(String[] args) {
        Ikan ikan1 = new Ikan("Koi", 10000);

        tampilkanIkan(ikan1);
    }

    static void tampilkanIkan(Ikan ikan) {
        System.out.println("Nama ikan: " + ikan.nama);
        System.out.println("Harga ikan: Rp" + ikan.harga);
    }
}
