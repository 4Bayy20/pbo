package Praktikum3;

import java.util.Scanner;
public class CelciusReamur {

    public static double CelciusReamur(float celcius) { // Function dengan parameter celcius
        return 0.8 * celcius; // Menghitung Celcius menjadi Reamur
    }

    public static void main(String[] args) { // Function utama program

        float celcius; // Variabel untuk menyimpan suhu Celcius
        double reamur; // Variabel untuk menyimpan hasil Reamur

        Scanner kbd = new Scanner(System.in); // Membuat Scanner untuk input

        System.out.print("Suhu dalam celcius = "); // Menampilkan teks input
        celcius = kbd.nextFloat(); // Mengambil nilai Celcius dari keyboard

        reamur = CelciusReamur(celcius); // Memanggil function dan mengirim parameter

        System.out.println("Suhu dalam reamur = " + reamur); // Menampilkan hasil Reamur
    }
}