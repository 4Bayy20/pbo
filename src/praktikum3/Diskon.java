package praktikum3;
import java.util.Scanner;
public class Diskon {
    
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan Jumlah Pembelian = ");
        double pembelian = input.nextDouble();
        
        if(pembelian >= 50000){
            double diskon = pembelian * 20 / 100;
            double total = pembelian - diskon;
            
            System.out.println("Diskon: " + diskon);
            System.out.println("Total: " + total);
        } else {
            System.out.println("Tidak dapat Diskon");
            System.out.println("Total Bayar = Rp" + pembelian);
        }
    }
    
}