package pertemuan05;

import java.util.Scanner;

public class tes {

    public static void tampilDaftarIkan() {
        System.out.println("== DAFTAR IKAN HIAS ==");
        System.out.println("1. " + cekNama(1) + ": Rp " + cekHarga(1));
        System.out.println("2. " + cekNama(2) + ": Rp " + cekHarga(2));
        System.out.println("3. " + cekNama(3) + ": Rp " + cekHarga(3));
        System.out.println("4. " + cekNama(4) + ": Rp " + cekHarga(4));
        System.out.println("========================");
    }

    public static String cekNama(int pilihan) {
        String nama = "";

        switch (pilihan) {
            case 1: nama = "Ikan Koi"; break;
            case 2: nama = "Ikan Cupang"; break;
            case 3: nama = "Ikan Guppy"; break;
            case 4: nama = "Ikan Molly"; break;
            default: nama = "Tidak Ada"; break;
        }
        return nama;
    }

    public static int cekHarga(int pilihan) {
        int harga = 0;

        switch (pilihan) {
            case 1: harga = 10000; break;
            case 2: harga = 5000; break;
            case 3: harga = 3000; break;
            case 4: harga = 4000; break;
            default: harga = 0; break;
        }
        return harga;
    }

    public static int hitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    public static int hitungDiskon(int total) {
        int diskon = 0;

        if (total >= 200000) {
            diskon = total * 10 / 100;
        } else if (total >= 100000) {
            diskon = total * 5 / 100;
        } else {
            diskon = 0;
        }

        return diskon;
    }

    public static void cetakStruk(
            String pembeli, String ikan, int jumlah,
            int diskon, int total, int bayar) {

        System.out.println("=== STRUK PEMBELIAN ===");
        System.out.println("Nama Pembeli : " + pembeli);
        System.out.println("Jenis Ikan   : " + ikan);
        System.out.println("Jumlah Ikan  : " + jumlah);
        System.out.println("Diskon       : Rp " + diskon);
        System.out.println("Total        : Rp " + total);
        System.out.println("Bayar        : Rp " + bayar);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== SISTEM PENJUALAN IKAN HIAS ===");
        System.out.print("Masukkan Nama Pembeli: ");
        String namaPembeli = input.nextLine();

        tampilDaftarIkan();

        System.out.print("Pilih Ikan (1-4): ");
        int pilihan = input.nextInt();

        System.out.print("Jumlah Ikan: ");
        int jumlah = input.nextInt();

        int harga = cekHarga(pilihan);

        if (harga == 0) {
            System.out.println("Pilihan Ikan nya ga ada!");
        } else if (jumlah <= 0) {
            System.out.println("Jumlah ikan harus lebih dari 0!");
        } else {
            String namaJenisIkan = cekNama(pilihan);

            int totalHarga = hitungTotal(harga, jumlah);
            int diskon = hitungDiskon(totalHarga);
            int bayar = totalHarga - diskon;

            cetakStruk(namaPembeli, namaJenisIkan, jumlah, diskon, totalHarga, bayar);
        }
        input.close();
    }
}