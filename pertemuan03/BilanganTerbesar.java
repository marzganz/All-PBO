package pertemuan03;

import java.util.Scanner;

public class BilanganTerbesar {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Bilangan 1 : ");
        int bilangan1 = input.nextInt();

        System.out.print("Masukan Bilangan 2 : ");
        int bilangan2 = input.nextInt();

        if (bilangan1 > bilangan2) {
            System.out.print("Bilangan Terbesar adalah : " + bilangan1);
        } else if (bilangan2 > bilangan1) {
            System.out.print("Bilangan Terbesar adalah : " + bilangan2);
        } else {
            System.out.print("Kedua Bilangan Sama Besar");
        }

        input.close();
    }
}