# Latihan Pertemuan 11 --- Exception Handling

## Soal 1 --- Tebak Output (try, catch, finally)

Perhatikan potongan kode berikut. Tuliskan output lengkap yang akan
muncul di console saat program dijalankan, lalu jelaskan singkat apakah
baris "B" ikut tercetak atau tidak beserta alasannya.

``` java
public class Soal1 {
    public static void main(String[] args) {
        int[] angka = {10, 20, 30};
        try {
            System.out.println("A");
            System.out.println(angka[3]);
            System.out.println("B");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
}
```

### Output yang akan muncul :

``` text
A
C
D
E
```

### Apakah huruf B ikut tercetak?

Tidak. Karena terjadi error pada angka\[3\], program langsung keluar
dari blok try dan masuk ke catch. Akibatnya, perintah
System.out.println("B"); tidak sempat dijalankan.

------------------------------------------------------------------------

## Soal 2 --- Identifikasi Jenis Exception

Sebutkan nama class Exception di Java yang akan muncul pada
masing-masing potongan kode berikut:

1.  `int hasil = 15 / 0;`
2.  `String nama = null; System.out.println(nama.length());`
3.  `int nilai = Integer.parseInt("sepuluh");`
4.  `int[] data = {1, 2}; System.out.println(data[5]);`

### JAWABAN :

1.  `int hasil = 15 / 0;` \| `ArithmeticException`
2.  `String nama = null; System.out.println(nama.length())` \|
    `NullPointerException`
3.  `int nilai = Integer.parseInt("sepuluh");` \|
    `NumberFormatException`
4.  `int[] data = {1, 2}; System.out.println(data[5]);` \|
    `ArrayIndexOutOfBoundsException`

------------------------------------------------------------------------

## Soal 3 --- Cari dan Perbaiki Bug (Debugging)

Kode di bawah ini bermaksud meminta input umur berupa angka secara
berulang sampai valid. Namun terdapat 2 kesalahan pada kode tersebut.
Temukan keduanya, jelaskan penyebabnya, lalu tulis versi perbaikannya.

``` java
Scanner sc = new Scanner(System.in);
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
    }
}
```

### JAWABAN :

Terdapat 2 kesalahan pada kode tersebut.

### Kesalahan pertama: Urutan catch salah.

``` java
catch (Exception e) {
    System.out.println("Terjadi error lain.");
} catch (InputMismatchException e) {
    System.out.println("Harus berupa angka!");
}
```

Penyebabnya adalah Exception merupakan induk dari
InputMismatchException. Jadi, ketika catch (Exception e) diletakkan
lebih dahulu, InputMismatchException sudah tertangkap oleh blok
tersebut. Akibatnya, blok catch (InputMismatchException e) tidak bisa
dijalankan.

### Kesalahan kedua: Scanner tidak membersihkan input yang salah.

Ketika pengguna memasukkan huruf, misalnya "abc", Scanner akan mengalami
InputMismatchException. Input yang salah tersebut masih tertinggal dan
harus dibuang menggunakan: `sc.next();`

### Kode yang sudah diperbaiki :

``` java
import java.util.Scanner;
import java.util.InputMismatchException;
public class Soal3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.next();

            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
            }
        }
    }
}
```

------------------------------------------------------------------------

## Soal 4 --- Penggunaan throw dan throws

Buatlah sebuah method public static void tarikSaldo(int saldo, int
jumlah) throws Exception dengan ketentuan:

-   Jika jumlah \<= 0, lempar exception dengan pesan "Jumlah penarikan
    harus lebih dari 0".
-   Jika jumlah \> saldo, lempar exception dengan pesan "Saldo tidak
    mencukupi".
-   Jika valid, tampilkan "Penarikan berhasil. Sisa saldo:" + (saldo -
    jumlah).

Kemudian panggil method tersebut dari main() di dalam blok try-catch
(uji dengan kasus gagal, misalnya tarikSaldo(50000, 100000)) dan
tampilkan pesan error menggunakan e.getMessage().

### JAWABAN :

``` java
public class Soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {

        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

### OUTPUT

``` text
Error: Saldo tidak mencukupi
```

------------------------------------------------------------------------

## Soal 5 --- Praktik Ngoding (Multi-catch + Loop + finally)

Buat program Java sederhana yang meminta user memasukkan dua bilangan
bulat a dan b melalui Scanner, lalu menampilkan hasil pembagian a / b.
Ketentuan:

1.  Tangani jika user memasukkan bukan angka (InputMismatchException).
2.  Tangani jika b bernilai 0 (ArithmeticException).
3.  Gunakan while (true) agar user diminta mengulang input sampai
    pembagian berhasil.
4.  Gunakan blok finally untuk mencetak "--- Proses pengecekan selesai
    ---" pada setiap percobaan.

### JAWABAN :

``` java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);

                break;

            } catch (InputMismatchException e) {
                System.out.println("Error: Input harus berupa angka!");
                sc.next();

            } catch (ArithmeticException e) {
                System.out.println("Error: Bilangan tidak boleh dibagi 0!");

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```

### OUTPUT

``` text
Masukkan bilangan a: 10
Masukkan bilangan b: 0
Error: Bilangan tidak boleh dibagi 0!
--- Proses pengecekan selesai ---

Masukkan bilangan a: abc
Error: Input harus berupa angka!
--- Proses pengecekan selesai ---

Masukkan bilangan a: 20
Masukkan bilangan b: 4
Hasil pembagian: 5
--- Proses pengecekan selesai ---
```
