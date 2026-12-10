package pertemuan01;

import java.util.Scanner;

public class LuasPersegiPanjang{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan lebar Persegi Panjang : ");
        double lebar = input.nextDouble();

        System.out.print("Masukan Panjang : ");
        double panjang = input.nextDouble();

        double luas = lebar * panjang;

        System.out.print("Luas Persegi Panjang adalah : " + luas);

        input.close();
    }
}