//Bonifasius Damar Setyo Nugroho
//20250801007
//Kerucut

package pertemuan02;

import java.util.Scanner;

public class kerucut {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Jari jari : ");
        double r = input.nextDouble();

        System.out.print("Masukan Tinggi : ");
        double t = input.nextDouble();

        double rumus = (1.0 / 3.0) * Math.PI * r * r * t;

        System.out.println("Volume Kerucut adalah : " + rumus);

        input.close();
    }
}