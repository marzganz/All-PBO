package pertemuan09;

public class Ikan {
    private String nama;
    private int harga;
    private int stok;

    public Ikan(String nama, int harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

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
}

class Koi extends Ikan {
    public Koi(int harga, int stok) {
        super("Ikan Koi", harga, stok);
    }
}

class Cupang extends Ikan {
    public Cupang(int harga, int stok) {
        super("Ikan Cupang", harga, stok);
    }
}

class Guppy extends Ikan {
    public Guppy(int harga, int stok) {
        super("Ikan Guppy", harga, stok);
    }
}

class Molly extends Ikan {
    public Molly(int harga, int stok) {
        super("Ikan Molly", harga, stok);
    }
}