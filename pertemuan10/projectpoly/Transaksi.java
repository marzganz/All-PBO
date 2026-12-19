package pertemuan10.projectpoly;
import java.util.Scanner;

public class Transaksi {
    // PERTEMUAN 5-6 - ENCAPSULATION
    private String namaPembeli;
    private Ikan ikanDibeli;
    private int jumlahBeli;

    // PERTEMUAN 7 - STATIC
    private static int nomorTransaksi = 1;
    public Transaksi(String namaPembeli) {
        
        this.namaPembeli = namaPembeli;
    }

    // PERTEMUAN 4 - METHOD DENGAN PARAMETER
    public boolean tambahItem(Ikan ikan, int jumlah) {
        if (jumlah <= 0 || jumlah > ikan.getStok()) {
            return false;
        }
        ikanDibeli = ikan;
        jumlahBeli = jumlah;
        return true;
    }

    public int hitungTotal() {
        return ikanDibeli.getHarga() * jumlahBeli;
    }

    // PROSES PEMBAYARAN
    public void prosesPembayaran(Scanner input) {
        int total = hitungTotal();
        System.out.println("Total pembayaran : Rp" + total);
        System.out.print("Uang diberikan : Rp");
        int uang = input.nextInt();

        if (uang < total) {
            System.out.println("Uang yang diberikan kurang.");
            System.out.println("Transaksi dibatalkan.");
            return;
        }
        ikanDibeli.setStok(ikanDibeli.getStok() - jumlahBeli);
        cetakStruk(uang);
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
