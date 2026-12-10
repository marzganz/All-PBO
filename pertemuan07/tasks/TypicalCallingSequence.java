package pertemuan07.tasks;

public class TypicalCallingSequence {

    public static void main(String[] args) {
        tampilkanMenu();
    }

    static void tampilkanMenu() {
        System.out.println("=== PENJUALAN IKAN HIAS ===");
        pilihIkan();
    }

    static void pilihIkan() {
        System.out.println("Ikan yang dipilih: Koi");
        hitungHarga();
    }

    static void hitungHarga() {
        int harga = 10000;
        int jumlah = 2;
        int total = harga * jumlah;

        System.out.println("Total harga: Rp" + total);
    }
}
