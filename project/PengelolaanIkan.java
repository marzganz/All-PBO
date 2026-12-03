import java.util.Scanner;

public class PengelolaanIkan {

    // PERTEMUAN 7 - ARRAY OBJECT
    private Ikan[] daftarIkan = new Ikan[100];
    private int jumlahIkan = 0;

    // CONSTRUCTOR
    public PengelolaanIkan() {

        // DATA IKAN AIR TAWAR
        daftarIkan[jumlahIkan++] = new IkanAirTawar("Koi", 10000, 20);
        daftarIkan[jumlahIkan++] = new IkanAirTawar("Guppy", 5000, 30);
        daftarIkan[jumlahIkan++] = new IkanAirTawar("Molly", 4000, 25);

        // DATA IKAN AIR LAUT
        daftarIkan[jumlahIkan++] = new IkanAirLaut("Nemo", 15000, 10);
        daftarIkan[jumlahIkan++] = new IkanAirLaut("Dory", 20000, 10);
        daftarIkan[jumlahIkan++] = new IkanAirLaut("Clownfish", 18000, 15);
    }

    // MENAMPILKAN DAFTAR IKAN
    public void tampilIkan() {

        if (jumlahIkan == 0) {
            System.out.println("Belum ada ikan yang tersedia.");
            return;
        }

        System.out.println("\n=== IKAN AIR TAWAR ===");

        int nomorTawar = 1;

        for (int i = 0; i < jumlahIkan; i++) {

            if (daftarIkan[i].getJenis().equals("Air Tawar")) {

                System.out.println(
                    nomorTawar + ". " +
                    daftarIkan[i].getNama() +
                    " - Rp" + daftarIkan[i].getHarga() +
                    " - Stok " + daftarIkan[i].getStok()
                );

                nomorTawar++;
            }
        }

        System.out.println("\n=== IKAN AIR LAUT ===");

        int nomorLaut = 1;

        for (int i = 0; i < jumlahIkan; i++) {

            if (daftarIkan[i].getJenis().equals("Air Laut")) {

                System.out.println(
                    nomorLaut + ". " +
                    daftarIkan[i].getNama() +
                    " - Rp" + daftarIkan[i].getHarga() +
                    " - Stok " + daftarIkan[i].getStok()
                );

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

        System.out.print("Nama ikan : ");
        String nama = input.nextLine();

        System.out.print("Jenis ikan (1. Air Tawar / 2. Air Laut) : ");
        int pilihanJenis = input.nextInt();

        System.out.print("Harga ikan : ");
        int harga = input.nextInt();

        System.out.print("Stok ikan : ");
        int stok = input.nextInt();

        input.nextLine();

        if (harga < 0 || stok < 0) {
            System.out.println("Harga dan stok tidak boleh kurang dari 0.");
            return;
        }

        if (pilihanJenis == 1) {

            daftarIkan[jumlahIkan] =
                new IkanAirTawar(nama, harga, stok);

        } else if (pilihanJenis == 2) {

            daftarIkan[jumlahIkan] =
                new IkanAirLaut(nama, harga, stok);

        } else {

            System.out.println("Jenis ikan tidak tersedia.");
            return;
        }

        jumlahIkan++;

        System.out.println("Ikan berhasil ditambahkan.");
    }

    // EDIT STOK
    public void editStok(Scanner input) {

        tampilIkan();

        if (jumlahIkan == 0) {
            return;
        }

        System.out.print("\nPilih jenis ikan (1. Air Tawar / 2. Air Laut) : ");
        int jenis = input.nextInt();

        System.out.print("Pilih nomor ikan : ");
        int nomor = input.nextInt();

        Ikan ikan = cariIkanBerdasarkanJenis(jenis, nomor);

        if (ikan == null) {
            System.out.println("Pilihan ikan tidak tersedia.");
            return;
        }

        System.out.println("Nama ikan : " + ikan.getNama());
        System.out.println("Stok saat ini : " + ikan.getStok());

        System.out.print("Masukkan stok baru : ");
        int stokBaru = input.nextInt();

        input.nextLine();

        if (stokBaru < 0) {
            System.out.println("Stok tidak boleh kurang dari 0.");
            return;
        }

        ikan.setStok(stokBaru);

        System.out.println("Stok berhasil diperbarui.");
    }

    // MENGHAPUS IKAN
    public void hapusIkan(Scanner input) {

        tampilIkan();

        if (jumlahIkan == 0) {
            return;
        }

        System.out.print("\nPilih jenis ikan (1. Air Tawar / 2. Air Laut) : ");
        int jenis = input.nextInt();

        System.out.print("Pilih nomor ikan yang ingin dihapus : ");
        int nomor = input.nextInt();

        int posisi = cariPosisiIkan(jenis, nomor);

        if (posisi == -1) {
            System.out.println("Pilihan ikan tidak tersedia.");
            return;
        }

        // MENGGESER DATA
        for (int i = posisi; i < jumlahIkan - 1; i++) {
            daftarIkan[i] = daftarIkan[i + 1];
        }

        daftarIkan[jumlahIkan - 1] = null;

        jumlahIkan--;

        System.out.println("Ikan berhasil dihapus.");
    }

    // MENCARI IKAN BERDASARKAN JENIS DAN NOMOR
    public Ikan cariIkanBerdasarkanJenis(int jenis, int nomor) {

        int nomorSekarang = 1;

        for (int i = 0; i < jumlahIkan; i++) {

            if (jenis == 1 &&
                daftarIkan[i].getJenis().equals("Air Tawar")) {

                if (nomorSekarang == nomor) {
                    return daftarIkan[i];
                }

                nomorSekarang++;
            }

            else if (jenis == 2 &&
                     daftarIkan[i].getJenis().equals("Air Laut")) {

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

        int nomorSekarang = 1;

        for (int i = 0; i < jumlahIkan; i++) {

            if (jenis == 1 &&
                daftarIkan[i].getJenis().equals("Air Tawar")) {

                if (nomorSekarang == nomor) {
                    return i;
                }

                nomorSekarang++;
            }

            else if (jenis == 2 &&
                     daftarIkan[i].getJenis().equals("Air Laut")) {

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