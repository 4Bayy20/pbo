package Praktikum3;
import java.util.Scanner;
public class KelilingLingkaran1 {
    
       public static double hitungkeliling(double jarijari) {
       return 2 * Math.PI * jarijari;
       }   
       public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       
           System.out.println("masukkan jari jari = ");
           double jarijari = input.nextDouble();
           
           double keliling = hitungkeliling(jarijari);
           
           System.out.println("keliling lingkaran = " + keliling);
       }
           
        
}