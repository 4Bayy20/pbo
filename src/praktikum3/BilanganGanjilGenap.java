package praktikum3;

import java.util.Scanner;

public class BilanganGanjilGenap {

    static void cekBilangan(int angka) {
        if (angka % 2 == 0) {
            System.out.println("Bilangan genap");
        } else {
            System.out.println("Bilangan ganjil");
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int angka;

        System.out.print("Masukkan bilangan = ");
        angka = input.nextInt();

        cekBilangan(angka);
    }
}