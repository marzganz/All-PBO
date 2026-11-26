public class MultipleInheritance {
    public static void main(String[] args) {
        Bebek bebek = new Bebek();

        bebek.terbang();
        bebek.berenang();
    }
}

interface Terbang {
    void terbang();
}

interface Berenang {
    void berenang();
}

class Bebek implements Terbang, Berenang {

    public void terbang() {
        System.out.println("Bebek bisa terbang");
    }

    public void berenang() {
        System.out.println("Bebek bisa berenang");
    }
}