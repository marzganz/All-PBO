package pertemuan04;

import java.util.Scanner;

public class PenjualanIkanHias {

    public static void tampilDaftarIkan() {
        System.out.println("---- DAFTAR IKAN HIAS ----");
        System.out.printf("1. %s : Rp %d\n", cekNama(1), cekHarga(1));
        System.out.printf("2. %s : Rp %d\n", cekNama(2), cekHarga(2));
        System.out.printf("3. %s : Rp %d\n", cekNama(3), cekHarga(3));
        System.out.printf("4. %s : Rp %d\n", cekNama(4), cekHarga(4));
        System.out.println("--------------------------");
    }

    public static String cekNama(int pilihan) {
        String nama = "";
        switch (pilihan) {
            case 1: nama = "Ikan Koi"; break;
            case 2: nama = "Ikan Cupang"; break;
            case 3: nama = "Ikan Guppy"; break;
            case 4: nama = "Ikan Komet"; break;
            default: nama = "Tidak ada";
        }
        return nama;
    }

    public static int cekHarga(int pilihan) {
        int harga = 0;
        switch (pilihan) {
            case 1: harga = 50000; break;
            case 2: harga = 25000; break;
            case 3: harga = 5000; break;
            case 4: harga = 10000; break;
            default: harga = 0;
        }
        return harga;
    }

    public static int hitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    public static int hitungDiskon(int total) {
        int diskon = 0;
        if (total >= 500000) {
            diskon = total * 10 / 100;  // diskon 10%
        } else if (total >= 200000) {
            diskon = total * 5 / 100;   // diskon 5%
        } else {
            diskon = 0;
        }
        return diskon;
    }

    public static void cetakStruk(String pembeli, String ikan, int jumlah, int total, int diskon, int bayar) {
        System.out.println();
        System.out.println("======== STRUK PEMBELIAN ========");
        System.out.println("Nama pembeli  : " + pembeli);
        System.out.println("Nama ikan     : " + ikan);
        System.out.println("Jumlah        : " + jumlah);
        System.out.println("Total harga   : Rp " + total);
        System.out.println("Diskon        : Rp " + diskon);
        System.out.println("Total bayar   : Rp " + bayar);
        System.out.println("=================================");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("== SISTEM PENJUALAN IKAN HIAS ==");
        System.out.print("Nama pembeli : ");
        String namaPembeli = input.nextLine();

        tampilDaftarIkan();

        System.out.print("Pilih ikan (1-4) : ");
        int pilihan = input.nextInt();
        System.out.print("Jumlah ikan      : ");
        int jumlah = input.nextInt();

        int harga = cekHarga(pilihan);

        if (harga == 0) {
            System.out.println("Pilihan ikan tidak ada.");
        } else if (jumlah <= 0) {
            System.out.println("Jumlah ikan harus lebih dari 0.");
        } else {
            String namaIkan = cekNama(pilihan);
            int total = hitungTotal(harga, jumlah);
            int diskon = hitungDiskon(total);
            int bayar = total - diskon;

            cetakStruk(namaPembeli, namaIkan, jumlah, total, diskon, bayar);
        }

        input.close();
    }
}