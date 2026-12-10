package pertemuan01;

import java.util.Scanner;

public class KelilingLingkaran{
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Jari Jari Lingkaran : ");
        double jarijari = input.nextDouble();

        double keliling = 2 * Math.PI * jarijari;

        System.out.print("Keliling Lingkaran adalah : " + keliling);
        
        input.close();
    }

}