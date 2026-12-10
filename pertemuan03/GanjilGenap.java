package pertemuan03;

import java.util.Scanner;

public class GanjilGenap {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Bilangan : ");
        int bilangan = input.nextInt();

        if (bilangan % 2 == 0) {
            System.out.print("Bilangan Genap");
        } else {
            System.out.print("Bilangan Ganjil");
        }

        input.close();
    }
}