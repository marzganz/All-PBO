// SUPERCLASS (induk) untuk semua jenis ikan
public class Ikan {
    private String nama;
    private int harga;
    private int stok;

    public Ikan(String nama, int harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public String getNama() { return nama; }
    public int getHarga() { return harga; }
    public int getStok() { return stok; }

    public void setNama(String nama) { this.nama = nama; }
    public void setHarga(int harga) { this.harga = harga; }
    public void setStok(int stok) { this.stok = stok; }

    // Method yang akan di-override oleh subclass
    public String getKategori() { return "Umum"; }
    public String getInfoTambahan() { return ""; }

    public String getInfo() {
        String info = nama + " - Rp " + harga + " - Stok: " + stok
                + " [" + getKategori() + "]";
        if (!getInfoTambahan().isEmpty()) {
            info += " (" + getInfoTambahan() + ")";
        }
        return info;
    }
}

// HIERARCHICAL INHERITANCE: Ikan -> IkanAirTawar (dan IkanAirLaut)
class IkanAirTawar extends Ikan {
    private int suhuAir; // suhu air ideal (Celsius)

    public IkanAirTawar(String nama, int harga, int stok, int suhuAir) {
        super(nama, harga, stok);
        this.suhuAir = suhuAir;
    }

    public int getSuhuAir() { return suhuAir; }
    public void setSuhuAir(int suhuAir) { this.suhuAir = suhuAir; }

    @Override
    public String getKategori() { return "Air Tawar"; }

    @Override
    public String getInfoTambahan() { return "Suhu air " + suhuAir + " C"; }
}

// HIERARCHICAL INHERITANCE: Ikan -> IkanAirLaut (dan IkanAirTawar)
class IkanAirLaut extends Ikan {
    private int kadarGaram; // kadar garam (ppt)

    public IkanAirLaut(String nama, int harga, int stok, int kadarGaram) {
        super(nama, harga, stok);
        this.kadarGaram = kadarGaram;
    }

    public int getKadarGaram() { return kadarGaram; }
    public void setKadarGaram(int kadarGaram) { this.kadarGaram = kadarGaram; }

    @Override
    public String getKategori() { return "Air Laut"; }

    @Override
    public String getInfoTambahan() { return "Kadar garam " + kadarGaram + " ppt"; }
}

// MULTILEVEL INHERITANCE: Ikan -> IkanAirTawar -> IkanKoi
class IkanKoi extends IkanAirTawar {
    private int ukuranCm;

    public IkanKoi(String nama, int harga, int stok, int suhuAir, int ukuranCm) {
        super(nama, harga, stok, suhuAir);
        this.ukuranCm = ukuranCm;
    }

    public int getUkuranCm() { return ukuranCm; }
    public void setUkuranCm(int ukuranCm) { this.ukuranCm = ukuranCm; }

    @Override
    public String getKategori() { return super.getKategori() + " - Koi"; }

    @Override
    public String getInfoTambahan() {
        return super.getInfoTambahan() + ", ukuran " + ukuranCm + " cm";
    }
}

// MULTILEVEL INHERITANCE: Ikan -> IkanAirTawar -> IkanCupang
class IkanCupang extends IkanAirTawar {
    private String warna;

    public IkanCupang(String nama, int harga, int stok, int suhuAir, String warna) {
        super(nama, harga, stok, suhuAir);
        this.warna = warna;
    }

    public String getWarna() { return warna; }
    public void setWarna(String warna) { this.warna = warna; }

    @Override
    public String getKategori() { return super.getKategori() + " - Cupang"; }

    @Override
    public String getInfoTambahan() {
        return super.getInfoTambahan() + ", warna " + warna;
    }
}
