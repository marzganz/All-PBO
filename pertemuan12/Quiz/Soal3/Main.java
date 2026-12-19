package pertemuan12.Quiz.Soal3;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // PERTEMUAN - ARRAY OBJECT
        Pengiriman[] layanan = {
            new Reguler(),
            new Express(),
            new ExpressPremium()
        };

        int jumlahTransaksi = 0;
        int totalPendapatan = 0;
        boolean keluar = false;

        while (!keluar) {

            boolean inputBerat = false;

            try {

                System.out.println("\n===== JASA PENGIRIMAN BARANG =====");
                System.out.println("1. Reguler");
                System.out.println("2. Express");
                System.out.println("3. Express Premium");
                System.out.println("0. Keluar");

                System.out.print("Pilih layanan : ");
                int pilihan = input.nextInt();

                if (pilihan == 0) {
                    keluar = true;
                    continue;
                }

                Pengiriman pengiriman = layanan[pilihan - 1];

                input.nextLine();
                System.out.print("Nama pelanggan : ");
                String nama = input.nextLine();

                System.out.print("Berat barang : ");
                inputBerat = true;
                int berat = input.nextInt();

                int totalBiaya = pengiriman.hitungBiaya(berat);

                System.out.println("\n===== STRUK PENGIRIMAN =====");

                System.out.println("Nama pelanggan : " + nama);

                System.out.println("Jenis layanan : "
                    + pengiriman.getNamaLayanan());

                System.out.println("Berat barang : "
                    + berat + " kg");

                System.out.println("Tarif per kg : Rp"
                    + pengiriman.getTarifPerKg());

                System.out.println("Biaya tambahan : Rp"
                    + pengiriman.getBiayaTambahan());

                System.out.println("Total biaya : Rp"
                    + totalBiaya);

                System.out.println("Transaksi berhasil.");

                jumlahTransaksi++;
                totalPendapatan += totalBiaya;

            } catch (InputMismatchException e) {

                if (inputBerat) {
                    System.out.println(
                        "Berat barang harus berupa bilangan bulat."
                    );
                } else {
                    System.out.println(
                        "Pilihan layanan harus berupa bilangan bulat."
                    );
                }

                input.nextLine();

                System.out.println("Transaksi gagal.");

            } catch (ArrayIndexOutOfBoundsException e) {

                System.out.println(
                    "Pilihan layanan tidak tersedia."
                );

                System.out.println("Transaksi gagal.");

            } catch (Exception e) {

                System.out.println(e.getMessage());

                System.out.println("Transaksi gagal.");

            } finally {

                if (!keluar) {
                    System.out.println(
                        "=== Proses transaksi selesai ==="
                    );
                }
            }
        }

        System.out.println("\n===== LAPORAN AKHIR =====");

        System.out.println("Jumlah transaksi berhasil : "
            + jumlahTransaksi);

        System.out.println("Total pendapatan : Rp"
            + totalPendapatan);

        System.out.println("Terima kasih. Program selesai.");

        input.close();
    }
}
