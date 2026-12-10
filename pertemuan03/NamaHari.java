package pertemuan03;

import java.util.Scanner;

public class NamaHari {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Kode Hari (0-6) : ");
        int kode = input.nextInt();

        if (kode == 0) {
            System.out.print("Minggu");
        } else if (kode == 1) {
            System.out.print("Senin");
        } else if (kode == 2) {
            System.out.print("Selasa");
        } else if (kode == 3) {
            System.out.print("Rabu");
        } else if (kode == 4) {
            System.out.print("Kamis");
        } else if (kode == 5) {
            System.out.print("Jumat");
        } else if (kode == 6) {
            System.out.print("Sabtu");
        } else {
            System.out.print("Kode hari tidak valid");
        }

        input.close();
    }
}