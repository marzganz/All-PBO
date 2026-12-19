package pertemuan11.projectexception;

import java.util.Scanner;

public class Transaksi {

    // PERTEMUAN 5-6 - ENCAPSULATION
    private String namaPembeli;
    private Ikan ikanDibeli;
    private int jumlahBeli;

    // PERTEMUAN 7 - STATIC
    private static int nomorTransaksi = 1;

    // PERTEMUAN 1 - CONSTRUCTOR
    public Transaksi(String namaPembeli) {

        // WEEK 11 - THROW DAN ILLEGALARGUMENTEXCEPTION
        if (namaPembeli == null || namaPembeli.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Nama pembeli tidak boleh kosong.");
        }

        this.namaPembeli = namaPembeli;
    }

    // PERTEMUAN 4 - METHOD DENGAN PARAMETER
    public boolean tambahItem(Ikan ikan, int jumlah) {

        // WEEK 11 - THROW DAN ILLEGALARGUMENTEXCEPTION
        if (ikan == null) {
            throw new IllegalArgumentException(
                "Ikan yang dipilih tidak tersedia.");
        }

        if (jumlah <= 0) {
            throw new IllegalArgumentException(
                "Jumlah pembelian harus lebih dari 0.");
        }

        if (jumlah > ikan.getStok()) {
            throw new IllegalArgumentException(
                "Jumlah pembelian melebihi stok yang tersedia.");
        }

        ikanDibeli = ikan;
        jumlahBeli = jumlah;

        return true;
    }

    // MENGHITUNG TOTAL PEMBAYARAN
    public int hitungTotal() {

        if (ikanDibeli == null) {
            throw new IllegalArgumentException(
                "Belum ada ikan yang dipilih.");
        }

        // WEEK 11 - ARITHMETICEXCEPTION
        return Math.multiplyExact(
            ikanDibeli.getHarga(), jumlahBeli);
    }

    // PROSES PEMBAYARAN
    public void prosesPembayaran(Scanner input) {

        try {

            int total = hitungTotal();

            System.out.println(
                "Total pembayaran : Rp" + total);

            int uang = InputHelper.bacaInt(
                input, "Uang diberikan : Rp");

            // WEEK 11 - THROW DAN ILLEGALARGUMENTEXCEPTION
            if (uang < 0) {
                throw new IllegalArgumentException(
                    "Uang pembayaran tidak boleh negatif.");
            }

            if (uang < total) {
                System.out.println(
                    "Uang yang diberikan kurang.");
                System.out.println(
                    "Transaksi dibatalkan.");
                return;
            }

            ikanDibeli.setStok(
                ikanDibeli.getStok() - jumlahBeli);

            cetakStruk(uang);

        } catch (ArithmeticException e) {

            // WEEK 11 - TRY CATCH ARITHMETICEXCEPTION
            System.out.println(
                "Kesalahan: Total pembayaran melebihi batas angka.");
            System.out.println("Transaksi dibatalkan.");

        } catch (IllegalArgumentException e) {

            // WEEK 11 - TRY CATCH ILLEGALARGUMENTEXCEPTION
            System.out.println(
                "Kesalahan pembayaran: " + e.getMessage());
            System.out.println("Transaksi dibatalkan.");
        }
    }

    // CETAK STRUK
    public void cetakStruk(int uang) {

        int total = hitungTotal();
        int kembalian = uang - total;

        System.out.println();
        System.out.println("=== STRUK PEMBELIAN ===");
        System.out.println("No Transaksi : " + nomorTransaksi);
        System.out.println("Nama Pembeli : " + namaPembeli);
        System.out.println("Ikan         : " + ikanDibeli.getNama());
        System.out.println("Jumlah       : " + jumlahBeli);
        System.out.println("Total        : Rp" + total);
        System.out.println("Uang         : Rp" + uang);
        System.out.println("Kembalian    : Rp" + kembalian);
        System.out.println("=======================");

        nomorTransaksi++;
    }
}
