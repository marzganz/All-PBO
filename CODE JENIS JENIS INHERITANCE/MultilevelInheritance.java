public class MultilevelInheritance {

    public static void main(String[] args) {
        Kucing kucing = new Kucing();

        kucing.makan();
        kucing.menyusui();
        kucing.mengeong();
    }
}

class Hewan {
    void makan() {
        System.out.println("Hewan sedang makan");
    }
}

class Mamalia extends Hewan {
    void menyusui() {
        System.out.println("Mamalia menyusui anaknya");
    }
}

class Kucing extends Mamalia {
    void mengeong() {
        System.out.println("Kucing mengeong");
    }
}