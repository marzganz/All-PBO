public class HierarchicalInheritance {
    public static void main(String[] args) {
        Kucing kucing = new Kucing();
        Anjing anjing = new Anjing();

        System.out.println("Kucing:");
        kucing.makan();
        kucing.mengeong();

        System.out.println();

        System.out.println("Anjing:");
        anjing.makan();
        anjing.menggonggong();
    }
}

class Hewan {
    void makan() {
        System.out.println("Hewan sedang makan");
    }
}

class Kucing extends Hewan {
    void mengeong() {
        System.out.println("Kucing mengeong");
    }
}

class Anjing extends Hewan {
    void menggonggong() {
        System.out.println("Anjing menggonggong");
    }
}