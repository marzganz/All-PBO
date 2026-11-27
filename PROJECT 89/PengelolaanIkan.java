import java.util.Scanner;

public class PengelolaanIkan {

    private Ikan[] daftarIkan = new Ikan[100];
    private int jumlahIkan = 0;

    public PengelolaanIkan() {

        // Menggunakan subclass
        daftarIkan[jumlahIkan++] = new Koi(10000, 20);
        daftarIkan[jumlahIkan++] = new Cupang(5000, 30);
        daftarIkan[jumlahIkan++] = new Guppy(3000, 50);
        daftarIkan[jumlahIkan++] = new Molly(4000, 25);
    }

    public int getJumlahIkan() {
        return jumlahIkan;
    }

    public Ikan getIkan(int index) {
        return daftarIkan[index];
    }

    public void tampilDaftarIkan() {

        System.out.println("\n=== DAFTAR IKAN HIAS ===");

        if (jumlahIkan == 0) {
            System.out.println("Belum ada data ikan.");
            return;
        }

        for (int i = 0; i < jumlahIkan; i++) {

            System.out.println(
                (i + 1) + ". "
                + daftarIkan[i].getNama()
                + " - Rp "
                + daftarIkan[i].getHarga()
                + " - Stok: "
                + daftarIkan[i].getStok()
            );
        }

        System.out.println("=======================");
    }

    public void tambahIkan(Scanner input) {

        if (jumlahIkan >= daftarIkan.length) {
            System.out.println("Data ikan sudah penuh.");
            return;
        }

        System.out.print("Nama ikan: ");
        String nama = input.nextLine();

        System.out.print("Harga ikan: ");
        int harga = input.nextInt();

        System.out.print("Stok ikan: ");
        int stok = input.nextInt();

        input.nextLine();

        if (nama.isEmpty() || harga <= 0 || stok < 0) {

            System.out.println("Data ikan tidak valid.");

        } else {

            daftarIkan[jumlahIkan] =
                new Ikan(nama, harga, stok);

            jumlahIkan++;

            System.out.println("Data ikan berhasil ditambahkan.");
        }
    }

    public void hapusIkan(Scanner input) {

        tampilDaftarIkan();

        if (jumlahIkan == 0) {
            return;
        }

        System.out.print("Nomor ikan yang dihapus: ");
        int nomor = input.nextInt();

        input.nextLine();

        if (nomor < 1 || nomor > jumlahIkan) {

            System.out.println("Nomor ikan tidak valid.");

        } else {

            for (int i = nomor - 1; i < jumlahIkan - 1; i++) {

                daftarIkan[i] = daftarIkan[i + 1];
            }

            jumlahIkan--;

            daftarIkan[jumlahIkan] = null;

            System.out.println("Data ikan berhasil dihapus.");
        }
    }

    public void editStok(Scanner input) {

        tampilDaftarIkan();

        if (jumlahIkan == 0) {
            return;
        }

        System.out.print("Nomor ikan yang ingin diedit: ");
        int nomor = input.nextInt();

        if (nomor < 1 || nomor > jumlahIkan) {

            System.out.println("Nomor ikan tidak valid.");

        } else {

            System.out.print("Masukkan stok baru: ");
            int stokBaru = input.nextInt();

            if (stokBaru < 0) {

                System.out.println("Stok tidak boleh negatif.");

            } else {

                daftarIkan[nomor - 1].setStok(stokBaru);

                System.out.println("Stok berhasil diperbarui.");
            }
        }

        input.nextLine();
    }
}