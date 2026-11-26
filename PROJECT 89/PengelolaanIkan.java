import java.util.Scanner;

public class PengelolaanIkan {
    private Ikan[] daftarIkan = new Ikan[100];
    private int jumlahIkan = 0;

    public PengelolaanIkan() {
        // Objek subclass disimpan di array bertipe superclass (Ikan)
        daftarIkan[jumlahIkan++] = new IkanKoi("Ikan Koi", 10000, 20, 24, 15);
        daftarIkan[jumlahIkan++] = new IkanCupang("Ikan Cupang", 5000, 30, 26, "Merah");
        daftarIkan[jumlahIkan++] = new IkanAirTawar("Ikan Guppy", 3000, 50, 25);
        daftarIkan[jumlahIkan++] = new IkanAirTawar("Ikan Molly", 4000, 25, 26);
        daftarIkan[jumlahIkan++] = new IkanAirLaut("Ikan Badut", 15000, 10, 33);
    }

    public int getJumlahIkan() { return jumlahIkan; }
    public Ikan getIkan(int index) { return daftarIkan[index]; }

    public void tampilDaftarIkan() {
        System.out.println("\n=== DAFTAR IKAN HIAS ===");
        if (jumlahIkan == 0) {
            System.out.println("Belum ada data ikan.");
        }
        for (int i = 0; i < jumlahIkan; i++) {
            System.out.println((i + 1) + ". " + daftarIkan[i].getInfo());
        }
        System.out.println("========================");
    }

    public void tambahIkan(Scanner input) {
        if (jumlahIkan >= daftarIkan.length) {
            System.out.println("Data ikan sudah penuh.");
            return;
        }
        System.out.println("Jenis ikan:");
        System.out.println("1. Ikan Air Tawar");
        System.out.println("2. Ikan Air Laut");
        System.out.println("3. Ikan Koi");
        System.out.println("4. Ikan Cupang");
        System.out.print("Pilih jenis: ");
        int jenis = input.nextInt();
        input.nextLine();
        if (jenis < 1 || jenis > 4) {
            System.out.println("Jenis ikan tidak valid.");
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
            Ikan baru;
            switch (jenis) {
                case 1:
                    System.out.print("Suhu air (C): ");
                    baru = new IkanAirTawar(nama, harga, stok, input.nextInt());
                    break;
                case 2:
                    System.out.print("Kadar garam (ppt): ");
                    baru = new IkanAirLaut(nama, harga, stok, input.nextInt());
                    break;
                case 3:
                    System.out.print("Suhu air (C): ");
                    int suhuKoi = input.nextInt();
                    System.out.print("Ukuran (cm): ");
                    baru = new IkanKoi(nama, harga, stok, suhuKoi, input.nextInt());
                    break;
                default:
                    System.out.print("Suhu air (C): ");
                    int suhuCupang = input.nextInt();
                    input.nextLine();
                    System.out.print("Warna: ");
                    baru = new IkanCupang(nama, harga, stok, suhuCupang, input.nextLine());
            }
            input.nextLine();
            daftarIkan[jumlahIkan++] = baru;
            System.out.println("Data ikan berhasil ditambahkan.");
        }
    }

    public void hapusIkan(Scanner input) {
        tampilDaftarIkan();
        if (jumlahIkan == 0) return;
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
        if (jumlahIkan == 0) return;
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
