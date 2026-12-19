package pertemuan12.projectstandard;

import java.util.ArrayList;
import java.util.Scanner;

public class PengelolaanIkan {

    // WEEK 12 - STANDARD TEMPLATE LIBRARY (JAVA COLLECTION)
    // MENGGUNAKAN ARRAYLIST UNTUK MENYIMPAN DATA IKAN
    private ArrayList<Ikan> daftarIkan = new ArrayList<Ikan>();

    // CONSTRUCTOR
    public PengelolaanIkan() {

        // DATA IKAN AIR TAWAR
        // WEEK 12 - ARRAYLIST ADD()
        daftarIkan.add(
            new IkanAirTawar("Koi", 10000, 20));
        daftarIkan.add(
            new IkanAirTawar("Guppy", 5000, 30));
        daftarIkan.add(
            new IkanAirTawar("Molly", 4000, 25));

        // DATA IKAN AIR LAUT
        // WEEK 12 - ARRAYLIST ADD()
        daftarIkan.add(
            new IkanAirLaut("Nemo", 15000, 10));
        daftarIkan.add(
            new IkanAirLaut("Dory", 20000, 10));
        daftarIkan.add(
            new IkanAirLaut("Clownfish", 18000, 15));
    }

    // MENAMPILKAN DAFTAR IKAN
    public void tampilIkan() {

        // WEEK 12 - ARRAYLIST SIZE()
        if (daftarIkan.size() == 0) {
            System.out.println("Belum ada ikan yang tersedia.");
            return;
        }

        System.out.println(
            "\n========== DAFTAR IKAN AIR TAWAR ==========\n");

        int nomorTawar = 1;

        for (int i = 0; i < daftarIkan.size(); i++) {

            // WEEK 12 - ARRAYLIST GET()
            if (daftarIkan.get(i).getJenis() == 1) {

                System.out.print(nomorTawar + ". ");

                // PERTEMUAN 10 - POLYMORPHISM
                daftarIkan.get(i).tampilkanInformasi();

                nomorTawar++;
            }
        }

        System.out.println(
            "\n========== DAFTAR IKAN AIR LAUT ==========\n");

        int nomorLaut = 1;

        for (int i = 0; i < daftarIkan.size(); i++) {

            // WEEK 12 - ARRAYLIST GET()
            if (daftarIkan.get(i).getJenis() == 2) {

                System.out.print(nomorLaut + ". ");

                // PERTEMUAN 10 - POLYMORPHISM
                daftarIkan.get(i).tampilkanInformasi();

                nomorLaut++;
            }
        }
    }

    // MENAMBAH IKAN
    public void tambahIkan(Scanner input) {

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

                // WEEK 12 - ARRAYLIST ADD()
                daftarIkan.add(
                    new IkanAirTawar(nama, harga, stok));

            } else if (pilihanJenis == 2) {

                // WEEK 12 - ARRAYLIST ADD()
                daftarIkan.add(
                    new IkanAirLaut(nama, harga, stok));

            } else {

                // WEEK 11 - THROW
                throw new IllegalArgumentException(
                    "Jenis ikan tidak tersedia.");
            }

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

        // WEEK 12 - ARRAYLIST SIZE()
        if (daftarIkan.size() == 0) {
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

        // WEEK 12 - ARRAYLIST SIZE()
        if (daftarIkan.size() == 0) {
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

            // WEEK 12 - ARRAYLIST REMOVE()
            daftarIkan.remove(posisi);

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

        // WEEK 12 - ARRAYLIST SIZE() DAN GET()
        for (int i = 0; i < daftarIkan.size(); i++) {

            if (daftarIkan.get(i).getJenis() == jenis) {

                if (nomorSekarang == nomor) {
                    return daftarIkan.get(i);
                }

                nomorSekarang++;
            }
        }

        return null;
    }

    // MENCARI POSISI ASLI IKAN DI ARRAYLIST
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

        // WEEK 12 - ARRAYLIST SIZE() DAN GET()
        for (int i = 0; i < daftarIkan.size(); i++) {

            if (daftarIkan.get(i).getJenis() == jenis) {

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
