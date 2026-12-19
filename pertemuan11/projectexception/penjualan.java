package pertemuan11.projectexception;

import java.util.Scanner;

public class penjualan {

    public static void main(String[] args) {

        // PERTEMUAN 1 - OBJECT
        Scanner input = new Scanner(System.in);
        PengelolaanIkan pengelolaan = new PengelolaanIkan();

        try {

            int pilihan;

            // PERTEMUAN 3 - DO WHILE
            do {

                System.out.println(
                    "\n=== SISTEM PENJUALAN IKAN HIAS ===");
                System.out.println("1. Lihat Ikan");
                System.out.println("2. Edit Stok");
                System.out.println("3. Tambah Ikan");
                System.out.println("4. Hapus Ikan");
                System.out.println("5. Pembelian Ikan");
                System.out.println("0. Keluar");

                pilihan = InputHelper.bacaInt(
                    input, "Pilih menu : ");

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
                        System.out.println(
                            "Pilihan menu tidak tersedia.");
                }

            } while (pilihan != 0);

        } finally {

            // WEEK 11 - FINALLY
            input.close();

            System.out.println(
                "Scanner berhasil ditutup.");
        }
    }

    // PERTEMUAN 4 - FUNCTION DAN PARAMETER
    public static void prosesPembelian(
            Scanner input,
            PengelolaanIkan pengelolaan) {

        System.out.println("\n=== PEMBELIAN IKAN ===");

        try {

            String namaPembeli = InputHelper.bacaString(
                input, "Nama pembeli : ");

            // PERTEMUAN 1 - OBJECT
            Transaksi transaksi =
                new Transaksi(namaPembeli);

            pengelolaan.tampilIkan();

            int jenis = InputHelper.bacaInt(
                input,
                "\nPilih jenis ikan (1. Air Tawar / 2. Air Laut) : ");

            int nomor = InputHelper.bacaInt(
                input, "Pilih nomor ikan : ");

            Ikan ikan = pengelolaan.cariIkan(jenis, nomor);

            // WEEK 11 - THROW DAN ILLEGALARGUMENTEXCEPTION
            if (ikan == null) {
                throw new IllegalArgumentException(
                    "Pilihan ikan tidak tersedia.");
            }

            System.out.println(
                "Nama ikan : " + ikan.getNama());
            System.out.println(
                "Harga : Rp" + ikan.getHarga());
            System.out.println(
                "Stok : " + ikan.getStok());

            int jumlah = InputHelper.bacaInt(
                input, "Jumlah beli : ");

            transaksi.tambahItem(ikan, jumlah);

            transaksi.prosesPembayaran(input);

        } catch (IllegalArgumentException e) {

            // WEEK 11 - TRY CATCH
            System.out.println(
                "Pembelian gagal: " + e.getMessage());
        }
    }
}
