# Latihan Pertemuan 11 --- Exception Handling

Berikut adalah soal dan jawaban latihan Exception Handling menggunakan
bahasa Java.

------------------------------------------------------------------------

## Soal 1 --- Tebak Output (`try`, `catch`, `finally`)

**Soal**

Perhatikan potongan kode berikut. Tuliskan output lengkap yang akan
muncul di console saat program dijalankan. Jelaskan juga apakah baris
`"B"` ikut tercetak atau tidak beserta alasannya.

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

**Jawaban**

Output yang muncul:

``` text
A
C
D
E
```

**Apakah huruf B ikut tercetak?**

Tidak. Program mengalami error saat menjalankan `angka[3]` karena indeks
array yang tersedia hanya `0`, `1`, dan `2`. Ketika exception terjadi,
program langsung keluar dari blok `try` dan menjalankan blok `catch`.
Karena itu, perintah untuk mencetak `"B"` tidak sempat dijalankan.

------------------------------------------------------------------------

## Soal 2 --- Identifikasi Jenis Exception

**Soal**

Sebutkan nama class Exception di Java yang akan muncul pada
masing-masing potongan kode berikut.

1.  `int hasil = 15 / 0;`
2.  `String nama = null; System.out.println(nama.length());`
3.  `int nilai = Integer.parseInt("sepuluh");`
4.  `int[] data = {1, 2}; System.out.println(data[5]);`

**Jawaban**

1.  `ArithmeticException` --- terjadi karena pembagian dengan angka nol.
2.  `NullPointerException` --- terjadi karena method `length()`
    dipanggil pada variabel yang bernilai `null`.
3.  `NumberFormatException` --- terjadi karena teks `"sepuluh"` tidak
    dapat diubah menjadi bilangan bulat.
4.  `ArrayIndexOutOfBoundsException` --- terjadi karena program
    mengakses indeks array yang berada di luar batas.

------------------------------------------------------------------------

## Soal 3 --- Cari dan Perbaiki Bug (Debugging)

**Soal**

Kode berikut bermaksud meminta input umur berupa angka secara berulang
sampai input valid. Namun, terdapat dua kesalahan pada kode tersebut.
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

**Jawaban**

Terdapat dua kesalahan pada kode tersebut.

**1. Urutan blok `catch` salah**

``` java
catch (Exception e) {
    System.out.println("Terjadi error lain.");
} catch (InputMismatchException e) {
    System.out.println("Harus berupa angka!");
}
```

`Exception` merupakan induk dari `InputMismatchException`. Jika
`catch (Exception e)` diletakkan lebih dahulu, exception dengan jenis
`InputMismatchException` sudah tertangkap oleh blok tersebut. Akibatnya,
blok `catch (InputMismatchException e)` tidak dapat dijalankan. Oleh
karena itu, blok `catch` yang lebih spesifik harus ditulis lebih dahulu.

**2. Input yang salah belum dibersihkan**

Saat pengguna memasukkan teks seperti `"abc"`, `Scanner` akan
menghasilkan `InputMismatchException`. Input yang salah tersebut masih
tertinggal di dalam scanner. Untuk membuangnya, gunakan `sc.next()` di
dalam blok `catch`.

**Kode yang sudah diperbaiki**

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

## Soal 4 --- Penggunaan `throw` dan `throws`

**Soal**

Buat method
`public static void tarikSaldo(int saldo, int jumlah) throws Exception`
dengan ketentuan:

-   Jika `jumlah <= 0`, lempar exception dengan pesan
    `"Jumlah penarikan harus lebih dari 0"`.
-   Jika `jumlah > saldo`, lempar exception dengan pesan
    `"Saldo tidak mencukupi"`.
-   Jika input valid, tampilkan `"Penarikan berhasil. Sisa saldo: "`
    diikuti hasil pengurangan saldo dengan jumlah penarikan.

Kemudian, panggil method tersebut dari `main()` menggunakan blok
`try-catch`. Uji dengan kasus gagal, misalnya
`tarikSaldo(50000, 100000)`, dan tampilkan pesan error menggunakan
`e.getMessage()`.

**Jawaban**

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

**Output**

``` text
Error: Saldo tidak mencukupi
```

------------------------------------------------------------------------

## Soal 5 --- Praktik Ngoding (Multi-catch, Loop, dan `finally`)

**Soal**

Buat program Java sederhana yang meminta pengguna memasukkan dua
bilangan bulat `a` dan `b` melalui `Scanner`, kemudian menampilkan hasil
pembagian `a / b`.

Ketentuan:

1.  Tangani input yang bukan angka menggunakan `InputMismatchException`.
2.  Tangani kondisi ketika `b` bernilai `0` menggunakan
    `ArithmeticException`.
3.  Gunakan `while (true)` agar pengguna diminta mengulang input sampai
    pembagian berhasil.
4.  Gunakan blok `finally` untuk mencetak
    `"--- Proses pengecekan selesai ---"` pada setiap percobaan.

**Jawaban**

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

**Contoh Output**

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
