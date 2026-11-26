public class HybridInheritance {
    public static void main(String[] args) {
        Kucing kucing = new Kucing();
        Burung burung = new Burung();

        System.out.println("Kucing:");
        kucing.makan();
        kucing.menyusui();
        kucing.mengeong();

        System.out.println();

        System.out.println("Burung:");
        burung.makan();
        burung.terbang();
    }
}

class Hewan {
    void makan() {
        System.out.println("Hewan sedang makan");
    }
}

class Mamalia extends Hewan {
    void menyusui() {
        System.out.println("Mamalia menyusui");
    }
}

class Kucing extends Mamalia {
    void mengeong() {
        System.out.println("Kucing mengeong");
    }
}

class Burung extends Hewan {
    void terbang() {
        System.out.println("Burung sedang terbang");
    }
}