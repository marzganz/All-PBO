package pertemuan03;

import java.util.Scanner;

public class Diskon {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Jumlah Pembelian : Rp ");
        double pembelian = input.nextDouble();

        double diskon;

        if (pembelian >= 500000) {
            diskon = pembelian * 0.20;
        } else if (pembelian >= 250000) {
            diskon = pembelian * 0.10;
        } else {
            diskon = 0;
        }

        double total = pembelian - diskon;

        System.out.println("Diskon : Rp " + diskon);
        System.out.println("Total Pembayaran : Rp " + total);

        input.close();
    }
}