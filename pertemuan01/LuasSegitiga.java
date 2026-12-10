package pertemuan01;

import java.util.Scanner;

public class LuasSegitiga{
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Alas Segitiga : ");
        double alas = input.nextDouble();

        System.out.print("Masukan Tinggi Segitiga : ");
        double tinggi = input.nextDouble();

        double luas = 0.5 * alas * tinggi;

        System.out.print("Luas Segitiga adalah : " + luas);

        input.close();
    }
}