package pertemuan09;

import java.util.Scanner;

public class penjualan {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        PengelolaanIkan pengelolaan =
            new PengelolaanIkan();

        Transaksi transaksi =
            new Transaksi();

        int pilihan;

        do {

            System.out.println(
                "\n=== SISTEM PENJUALAN IKAN HIAS ==="
            );

            System.out.println("1. Tampilkan Daftar Ikan");
            System.out.println("2. Tambah Data Ikan");
            System.out.println("3. Hapus Data Ikan");
            System.out.println("4. Edit Stok Ikan");
            System.out.println("5. Penjualan Ikan");
            System.out.println("0. Keluar");

            System.out.print("Pilih menu: ");

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                case 1:
                    pengelolaan.tampilDaftarIkan();
                    break;

                case 2:
                    pengelolaan.tambahIkan(input);
                    break;

                case 3:
                    pengelolaan.hapusIkan(input);
                    break;

                case 4:
                    pengelolaan.editStok(input);
                    break;

                case 5:
                    transaksi.penjualanIkan(
                        input,
                        pengelolaan
                    );
                    break;

                case 0:
                    System.out.println(
                        "Program selesai."
                    );
                    break;

                default:
                    System.out.println(
                        "Pilihan tidak valid."
                    );
            }

        } while (pilihan != 0);

        input.close();
    }
}