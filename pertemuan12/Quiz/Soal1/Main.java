package pertemuan12.Quiz.Soal1;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== PROGRAM SUARA HEWAN =====");
        System.out.println("1. Kucing");
        System.out.println("2. Anjing");

        try {
        
            System.out.print("Masukkan pilihan : ");
            int pilihan = input.nextInt();

            Hewan hewan;

            if (pilihan == 1) {
                hewan = new Kucing();

            } else if (pilihan == 2) {
                hewan = new Anjing();

            } else {
                System.out.println("Pilihan hewan tidak tersedia.");
                input.close();
                return;
            }

            System.out.println("Hewan yang dipilih : " + hewan.nama);
            System.out.print("Suara hewan : ");
            hewan.suara();

        } catch (InputMismatchException e) {
            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");

        }

        input.close();
    }
}
