package ProjectAkhir;

import java.util.Scanner;

public class buku1 {

    static class Buku {
        String Judul, Penulis;
        int tahunTerbit;

        Buku(String judul, String penulis, int tahunTerbit) {
            this.Judul = judul;
            this.Penulis = penulis;
            this.tahunTerbit = tahunTerbit;
        }

        void tampilkanInfo() {
            System.out.println("\n=== DATA BUKU ===");
            System.out.println("Judul       : " + Judul);
            System.out.println("Penulis     : " + Penulis);
            System.out.println("Tahun Terbit: " + tahunTerbit);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== Data Buku  ===");
        System.out.print("Judul buku = ");
           String judul1 = input.nextLine();

        System.out.print("Penulis = ");
        String penulis1 = input.nextLine();

        System.out.print("tahun terbit = ");
        int tahun1 = input.nextInt();
        input.nextLine();

        System.out.println("\n=== INPUT DATA BUKU 2 ===");
        System.out.print("Judul Buku: ");
        String judul2 = input.nextLine();

        System.out.print("Penulis: ");
        String penulis2 = input.nextLine();

        System.out.print("tahun terbit: ");
        int tahun2 = input.nextInt();

        Buku buku1 = new Buku(judul1, penulis1, tahun1);
        Buku buku2 = new Buku(judul2, penulis2, tahun2);

        buku1.tampilkanInfo();
        buku2.tampilkanInfo();
    }
}