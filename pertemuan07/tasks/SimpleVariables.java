package pertemuan07.tasks;

public class SimpleVariables {

    public static void main(String[] args) {
        int harga = 10000;
        int jumlah = 3;

        hitungTotal(harga, jumlah);
    }

    static void hitungTotal(int harga, int jumlah) {
        int total = harga * jumlah;

        System.out.println("Harga ikan: Rp" + harga);
        System.out.println("Jumlah ikan: " + jumlah);
        System.out.println("Total harga: Rp" + total);
    }
}
