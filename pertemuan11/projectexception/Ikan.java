package pertemuan11.projectexception;

public class Ikan {

    // PERTEMUAN 1 - CLASS, OBJECT, ATTRIBUTE, CONSTRUCTOR
    private String nama;
    private int harga;
    private int stok;

    public Ikan(String nama, int harga, int stok) {
        setNama(nama);
        setHarga(harga);
        setStok(stok);
    }

    // PERTEMUAN 5-6 - ENCAPSULATION
    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // WEEK 11 - THROW DAN ILLEGALARGUMENTEXCEPTION
    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Nama ikan tidak boleh kosong.");
        }
        this.nama = nama;
    }

    // WEEK 11 - THROW DAN ILLEGALARGUMENTEXCEPTION
    public void setHarga(int harga) {
        if (harga < 0) {
            throw new IllegalArgumentException(
                "Harga tidak boleh negatif.");
        }
        this.harga = harga;
    }

    // WEEK 11 - THROW DAN ILLEGALARGUMENTEXCEPTION
    public void setStok(int stok) {
        if (stok < 0) {
            throw new IllegalArgumentException(
                "Stok tidak boleh negatif.");
        }
        this.stok = stok;
    }

    // PERTEMUAN 8-9 - INHERITANCE
    public int getJenis() {
        return 0;
    }

    // PERTEMUAN 10 - POLYMORPHISM
    public void tampilkanInformasi() {
        System.out.println(
            nama + " (Rp" + harga + ") - Stok: " + stok);
    }
}
