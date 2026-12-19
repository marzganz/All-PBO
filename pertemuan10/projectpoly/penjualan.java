package pertemuan10.projectpoly;
import java.util.Scanner;

public class penjualan {
    public static void main(String[] args) {

        // PERTEMUAN 1 - OBJECT
        Scanner input = new Scanner(System.in);
        PengelolaanIkan pengelolaan = new PengelolaanIkan();
        int pilihan;

        // PERTEMUAN 3 - DO WHILE
        do {

            System.out.println("\n=== SISTEM PENJUALAN IKAN HIAS ===");
            System.out.println("1. Lihat Ikan");
            System.out.println("2. Edit Stok");
            System.out.println("3. Tambah Ikan");
            System.out.println("4. Hapus Ikan");
            System.out.println("5. Pembelian Ikan");
            System.out.println("0. Keluar");

            System.out.print("Pilih menu : ");
            pilihan = input.nextInt();
            input.nextLine();

            // PERTEMUAN 3 - SWITCH
            switch (pilihan) {

                case 1:
                    pengelolaan.tampilIkan();
                    break;
                case 2:
                    pengelolaan.editStok(input);
                    break;
                case 3:
                    pengelolaan.tambahIkan(input);
                    break;
                case 4:
                    pengelolaan.hapusIkan(input);
                    break;
                case 5:
                    prosesPembelian(input, pengelolaan);
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan menu tidak tersedia.");
            }

        } while (pilihan != 0);
        input.close();
    }

    // PERTEMUAN 4 - FUNCTION DAN PARAMETER
    public static void prosesPembelian(
            Scanner input,
            PengelolaanIkan pengelolaan) {

        System.out.println("\n=== PEMBELIAN IKAN ===");
        System.out.print("Nama pembeli : ");
        String namaPembeli = input.nextLine();

        // PERTEMUAN 1 - OBJECT
        Transaksi transaksi = new Transaksi(namaPembeli);
        pengelolaan.tampilIkan();
        System.out.print("\nPilih jenis ikan (1. Air Tawar / 2. Air Laut) : ");
        int jenis = input.nextInt();
        System.out.print("Pilih nomor ikan : ");
        int nomor = input.nextInt();
        Ikan ikan = pengelolaan.cariIkan(jenis, nomor);

        if (ikan == null) {
            System.out.println("Pilihan ikan tidak tersedia.");
        } else {
            System.out.println("Nama ikan : " + ikan.getNama());
            System.out.println("Harga : Rp" + ikan.getHarga());
            System.out.println("Stok : " + ikan.getStok());
            System.out.print("Jumlah beli : ");
            int jumlah = input.nextInt();

            if (transaksi.tambahItem(ikan, jumlah)) {
                transaksi.prosesPembayaran(input);
            } else {
                System.out.println("Jumlah pembelian tidak tersedia.");
                System.out.println("Pastikan jumlah tidak melebihi stok.");
            }
        }
    }
}
