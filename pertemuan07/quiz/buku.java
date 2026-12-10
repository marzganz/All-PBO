package pertemuan07.quiz;

public class buku{
    String judul;
    String penulis;
    int tahunTerbit;

    public buku(String judul, String penulis, int tahunTerbit){
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilinfo() {
        System.out.println("DATA BUKU");
        System.out.println("Judul Buku : " + judul);
        System.out.println("Nama Penulis : " + penulis);
        System.out.println("Tahun Terbit : " + tahunTerbit);
        System.out.println();
    }

    public static void main(String[] args) {
        buku buku1 = new buku("Pemrograman Objek", "Rendy", 1999);
        buku buku2 = new buku("Laskar Pelangi", "Hakim", 2007);

        buku1.tampilinfo();
        buku2.tampilinfo();
    }
}
