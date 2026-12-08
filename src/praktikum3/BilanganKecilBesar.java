package praktikum3;

import java.util.Scanner;

public class BilanganKecilBesar {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int a, b;

        System.out.print("Masukkan bilangan pertama = ");
        a = input.nextInt();

        System.out.print("Masukkan bilangan kedua = ");
        b = input.nextInt();

        if (a < b) {
            System.out.println("Bilangan terbesar = " + b);
            System.out.println("Bilangan terkecil = " + a);
        } else {
            System.out.println("Bilangan terbesar = " + a);
            System.out.println("Bilangan terkecil = " + b);
        }
    }
}