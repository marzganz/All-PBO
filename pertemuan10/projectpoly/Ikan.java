package pertemuan10.projectpoly;

public class Ikan {

    // PERTEMUAN 1 - CLASS, OBJECT, ATTRIBUTE, CONSTRUCTOR
    private String nama;
    private int harga;
    private int stok;

    public Ikan(String nama, int harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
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
    public void setNama(String nama) {
        this.nama = nama;
    }
    public void setHarga(int harga) {
        this.harga = harga;
    }
    public void setStok(int stok) {
        this.stok = stok;
    }

    // PERTEMUAN 8-9 - INHERITANCE
    public int getJenis() {
        return 0;
    }

    // PERTEMUAN 10 - POLYMORPHISM
    public void tampilkanInformasi() {
        System.out.println(nama + " (Rp" + harga + ") - Stok: " + stok);
    }
}
