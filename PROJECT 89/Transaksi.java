import java.util.Scanner;

public class Transaksi {

    public int hitungTotal(int harga, int jumlah) {
        return harga * jumlah;
    }

    public int hitungDiskon(int total) {

        if (total >= 200000) {
            return total * 10 / 100;

        } else if (total >= 100000) {
            return total * 5 / 100;

        } else {
            return 0;
        }
    }

    public void penjualanIkan(
        Scanner input,
        PengelolaanIkan pengelolaan
    ) {

        if (pengelolaan.getJumlahIkan() == 0) {

            System.out.println("Belum ada data ikan.");
            return;
        }

        System.out.print("Nama pembeli: ");
        String pembeli = input.nextLine();

        if (pembeli.isEmpty()) {

            System.out.println("Nama pembeli harus diisi.");
            return;
        }

        pengelolaan.tampilDaftarIkan();

        System.out.print("Pilih nomor ikan: ");
        int nomor = input.nextInt();

        if (nomor < 1 ||
            nomor > pengelolaan.getJumlahIkan()) {

            input.nextLine();

            System.out.println("Nomor ikan tidak valid.");
            return;
        }

        // Mengambil objek subclass melalui tipe Ikan
        Ikan ikan = pengelolaan.getIkan(nomor - 1);

        System.out.print("Jumlah pembelian: ");
        int jumlah = input.nextInt();

        if (jumlah <= 0) {

            input.nextLine();

            System.out.println("Jumlah harus lebih dari 0.");
            return;
        }

        if (jumlah > ikan.getStok()) {

            input.nextLine();

            System.out.println("Stok ikan tidak mencukupi.");
            return;
        }

        int total =
            hitungTotal(ikan.getHarga(), jumlah);

        int diskon =
            hitungDiskon(total);

        int bayar =
            total - diskon;

        System.out.println("Total harga : Rp " + total);
        System.out.println("Diskon      : Rp " + diskon);
        System.out.println("Total bayar : Rp " + bayar);

        System.out.print("Uang pembayaran: Rp ");
        int uang = input.nextInt();

        input.nextLine();

        if (uang < bayar) {

            System.out.println(
                "Uang pembayaran tidak cukup."
            );

            System.out.println(
                "Transaksi dibatalkan."
            );

            return;
        }

        ikan.setStok(
            ikan.getStok() - jumlah
        );

        cetakStruk(
            pembeli,
            ikan,
            jumlah,
            total,
            diskon,
            bayar,
            uang
        );
    }

    public void cetakStruk(
        String pembeli,
        Ikan ikan,
        int jumlah,
        int total,
        int diskon,
        int bayar,
        int uang
    ) {

        System.out.println("\n=== STRUK PEMBELIAN ===");

        System.out.println(
            "Nama Pembeli : " + pembeli
        );

        System.out.println(
            "Jenis Ikan   : " + ikan.getNama()
        );

        System.out.println(
            "Harga Satuan : Rp " + ikan.getHarga()
        );

        System.out.println(
            "Jumlah       : " + jumlah
        );

        System.out.println(
            "Total Harga  : Rp " + total
        );

        System.out.println(
            "Diskon       : Rp " + diskon
        );

        System.out.println(
            "Total Bayar  : Rp " + bayar
        );

        System.out.println(
            "Uang Bayar   : Rp " + uang
        );

        System.out.println(
            "Kembalian    : Rp " + (uang - bayar)
        );

        System.out.println(
            "Stok Tersisa : " + ikan.getStok()
        );

        System.out.println("=======================");
    }
}