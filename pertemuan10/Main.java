package pertemuan10;

public class Main {

    public static void main(String[] args) {

        Hewan hewan1 = new Burung("Elang");
        Hewan hewan2 = new Kucing("Persia");
        Hewan hewan3 = new Anjing("Golden Retriever");

        System.out.println("=== BURUNG ===");
        hewan1.bergerak();
        hewan1.bersuara();
        hewan1.berkembangBiak();

        System.out.println("\n=== KUCING ===");
        hewan2.bergerak();
        hewan2.bersuara();
        hewan2.berkembangBiak();

        System.out.println("\n=== ANJING ===");
        hewan3.bergerak();
        hewan3.bersuara();
        hewan3.berkembangBiak();
    }
}