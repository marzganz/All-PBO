package pertemuan11.projectexception;

import java.util.Scanner;

public class PengelolaanIkan {

    // PERTEMUAN 7 - ARRAY OBJECT
    private Ikan[] daftarIkan = new Ikan[100];
    private int jumlahIkan = 0;

    // CONSTRUCTOR
    public PengelolaanIkan() {

        // DATA IKAN AIR TAWAR
        daftarIkan[jumlahIkan++] =
            new IkanAirTawar("Koi", 10000, 20);
        daftarIkan[jumlahIkan++] =
            new IkanAirTawar("Guppy", 5000, 30);
        daftarIkan[jumlahIkan++] =
            new IkanAirTawar("Molly", 4000, 25);

        // DATA IKAN AIR LAUT
        daftarIkan[jumlahIkan++] =
            new IkanAirLaut("Nemo", 15000, 10);
        daftarIkan[jumlahIkan++] =
            new IkanAirLaut("Dory", 20000, 10);
        daftarIkan[jumlahIkan++] =
            new IkanAirLaut("Clownfish", 18000, 15);
    }

    // MENAMPILKAN DAFTAR IKAN
    public void tampilIkan() {

        if (jumlahIkan == 0) {
            System.out.println("Belum ada ikan yang tersedia.");
            return;
        }

        System.out.println(
            "\n========== DAFTAR IKAN AIR TAWAR ==========\n");

        int nomorTawar = 1;

        for (int i = 0; i < jumlahIkan; i++) {
            if (daftarIkan[i].getJenis() == 1) {
                System.out.print(nomorTawar + ". ");

                // PERTEMUAN 10 - POLYMORPHISM
                daftarIkan[i].tampilkanInformasi();

                nomorTawar++;
            }
        }

        System.out.println(
            "\n========== DAFTAR IKAN AIR LAUT ==========\n");

        int nomorLaut = 1;

        for (int i = 0; i < jumlahIkan; i++) {
            if (daftarIkan[i].getJenis() == 2) {
                System.out.print(nomorLaut + ". ");

                // PERTEMUAN 10 - POLYMORPHISM
                daftarIkan[i].tampilkanInformasi();

                nomorLaut++;
            }
        }
    }

    // MENAMBAH IKAN
    public void tambahIkan(Scanner input) {

        if (jumlahIkan >= 100) {
            System.out.println("Data ikan sudah penuh.");
            return;
        }

        System.out.println("\n=== TAMBAH IKAN ===");

        try {

            String nama = InputHelper.bacaString(
                input, "Nama ikan : ");

            int pilihanJenis = InputHelper.bacaInt(
                input, "Jenis ikan (1. Air Tawar / 2. Air Laut) : ");

            int harga = InputHelper.bacaInt(
                input, "Harga ikan : ");

            int stok = InputHelper.bacaInt(
                input, "Stok ikan : ");

            // WEEK 11 - THROW DAN ILLEGALARGUMENTEXCEPTION
            if (harga < 0 || stok < 0) {
                throw new IllegalArgumentException(
                    "Harga dan stok tidak boleh kurang dari 0.");
            }

            if (pilihanJenis == 1) {

                daftarIkan[jumlahIkan] =
                    new IkanAirTawar(nama, harga, stok);

            } else if (pilihanJenis == 2) {

                daftarIkan[jumlahIkan] =
                    new IkanAirLaut(nama, harga, stok);

            } else {

                // WEEK 11 - THROW
                throw new IllegalArgumentException(
                    "Jenis ikan tidak tersedia.");
            }

            jumlahIkan++;

            System.out.println("Ikan berhasil ditambahkan.");

        } catch (IllegalArgumentException e) {

            // WEEK 11 - TRY CATCH
            System.out.println(
                "Gagal menambahkan ikan: " + e.getMessage());
        }
    }

    // EDIT STOK
    public void editStok(Scanner input) {

        tampilIkan();

        if (jumlahIkan == 0) {
            return;
        }

        try {

            int jenis = InputHelper.bacaInt(
                input,
                "\nPilih jenis ikan (1. Air Tawar / 2. Air Laut) : ");

            int nomor = InputHelper.bacaInt(
                input, "Pilih nomor ikan : ");

            Ikan ikan = cariIkanBerdasarkanJenis(jenis, nomor);

            if (ikan == null) {
                throw new IllegalArgumentException(
                    "Pilihan ikan tidak tersedia.");
            }

            System.out.println("Nama ikan : " + ikan.getNama());
            System.out.println("Stok saat ini : " + ikan.getStok());

            int stokBaru = InputHelper.bacaInt(
                input, "Masukkan stok baru : ");

            // WEEK 11 - THROW DAN ILLEGALARGUMENTEXCEPTION
            ikan.setStok(stokBaru);

            System.out.println("Stok berhasil diperbarui.");

        } catch (IllegalArgumentException e) {

            // WEEK 11 - TRY CATCH
            System.out.println(
                "Gagal mengubah stok: " + e.getMessage());
        }
    }

    // MENGHAPUS IKAN
    public void hapusIkan(Scanner input) {

        tampilIkan();

        if (jumlahIkan == 0) {
            return;
        }

        try {

            int jenis = InputHelper.bacaInt(
                input,
                "\nPilih jenis ikan (1. Air Tawar / 2. Air Laut) : ");

            int nomor = InputHelper.bacaInt(
                input, "Pilih nomor ikan yang ingin dihapus : ");

            int posisi = cariPosisiIkan(jenis, nomor);

            if (posisi == -1) {
                throw new IllegalArgumentException(
                    "Pilihan ikan tidak tersedia.");
            }

            // MENGGESER DATA
            for (int i = posisi; i < jumlahIkan - 1; i++) {
                daftarIkan[i] = daftarIkan[i + 1];
            }

            daftarIkan[jumlahIkan - 1] = null;
            jumlahIkan--;

            System.out.println("Ikan berhasil dihapus.");

        } catch (IllegalArgumentException e) {

            // WEEK 11 - TRY CATCH
            System.out.println(
                "Gagal menghapus ikan: " + e.getMessage());
        }
    }

    // MENCARI IKAN BERDASARKAN JENIS DAN NOMOR
    public Ikan cariIkanBerdasarkanJenis(int jenis, int nomor) {

        // WEEK 11 - THROW DAN ILLEGALARGUMENTEXCEPTION
        if (jenis != 1 && jenis != 2) {
            throw new IllegalArgumentException(
                "Jenis ikan tidak valid.");
        }

        if (nomor <= 0) {
            throw new IllegalArgumentException(
                "Nomor ikan harus lebih dari 0.");
        }

        int nomorSekarang = 1;

        for (int i = 0; i < jumlahIkan; i++) {

            if (daftarIkan[i].getJenis() == jenis) {

                if (nomorSekarang == nomor) {
                    return daftarIkan[i];
                }

                nomorSekarang++;
            }
        }

        return null;
    }

    // MENCARI POSISI ASLI IKAN DI ARRAY
    public int cariPosisiIkan(int jenis, int nomor) {

        // WEEK 11 - THROW DAN ILLEGALARGUMENTEXCEPTION
        if (jenis != 1 && jenis != 2) {
            throw new IllegalArgumentException(
                "Jenis ikan tidak valid.");
        }

        if (nomor <= 0) {
            throw new IllegalArgumentException(
                "Nomor ikan harus lebih dari 0.");
        }

        int nomorSekarang = 1;

        for (int i = 0; i < jumlahIkan; i++) {

            if (daftarIkan[i].getJenis() == jenis) {

                if (nomorSekarang == nomor) {
                    return i;
                }

                nomorSekarang++;
            }
        }

        return -1;
    }

    // MENCARI IKAN UNTUK PEMBELIAN
    public Ikan cariIkan(int jenis, int nomor) {
        return cariIkanBerdasarkanJenis(jenis, nomor);
    }
}
