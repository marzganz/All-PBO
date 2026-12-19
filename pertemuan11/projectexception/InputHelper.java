package pertemuan11.projectexception;
import java.util.Scanner;

public class InputHelper {

    // WEEK 11 - EXCEPTION HANDLING
    // NUMBERFORMATEXCEPTION DAN TRY-CATCH
    public static int bacaInt(Scanner input, String pesan) {

        while (true) {
            try {
                System.out.print(pesan);
                return Integer.parseInt(input.nextLine().trim());

            } catch (NumberFormatException e) {
                System.out.println(
                    "Input harus berupa angka. Silakan coba lagi.");
            }
        }
    }

    // WEEK 11 - VALIDASI INPUT STRING
    public static String bacaString(Scanner input, String pesan) {

        while (true) {
            System.out.print(pesan);
            String teks = input.nextLine().trim();

            if (!teks.isEmpty()) {
                return teks;
            }

            System.out.println("Input tidak boleh kosong.");
        }
    }
}
