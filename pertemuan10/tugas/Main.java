package pertemuan10.tugas;

public class Main {

    public static void main(String[] args) {

        Hewan hewan1 = new Kucing("Miko");
        Hewan hewan2 = new Anjing("Bruno");
        Hewan hewan3 = new Burung("Rio");

        System.out.println("=== KUCING ===");
        hewan1.bergerak();
        hewan1.bersuara();
        hewan1.berkembangBiak();

        System.out.println("\n=== ANJING ===");
        hewan2.bergerak();
        hewan2.bersuara();
        hewan2.berkembangBiak();

        System.out.println("\n=== BURUNG ===");
        hewan3.bergerak();
        hewan3.bersuara();
        hewan3.berkembangBiak();
    }
}