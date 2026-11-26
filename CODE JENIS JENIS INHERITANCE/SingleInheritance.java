public class SingleInheritance {
    public static void main(String[] args) {
        Anjing anjing = new Anjing();

        anjing.makan();
        anjing.menggonggong();
    }
}

class Hewan {
    void makan() {
        System.out.println("Hewan sedang makan");
    }
}

class Anjing extends Hewan {
    void menggonggong() {
        System.out.println("Anjing sedang menggonggong");
    }
}