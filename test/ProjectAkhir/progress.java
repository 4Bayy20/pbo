package ProjectAkhir;
import java.util.Scanner;

// SUPERCLASS
class Rental {
    String nama;
    String jenisPS;
    int lama;

    public Rental() {
        this.nama = "";
        this.jenisPS = "PS4";
        this.lama = 0;
    }
    public Rental(String nama, String jenisPS, int lama) {
        this.nama = nama;
        this.jenisPS = jenisPS;
        this.lama = lama;
    }

    public void setnama(String nama) { this.nama = nama; }
    public void setjenisPS(String jenisPS) { this.jenisPS = jenisPS; }
    public void setlama(int lama) { this.lama = lama; }

    public String getnama() { return nama; }
    public String getjenisPS() { return jenisPS; }
    public int getlama() { return lama; }

    // Method ini akan di-override oleh subclass
    public int hitungHarga() {
        return 8000;
    }

    public int hitungTotal() {
        return hitungHarga() * lama;
    }
}

// SUBCLASS (INHERITANCE + OVERRIDING)
class RentalPS5 extends Rental {
    public RentalPS5() {
        super("","PS5", 0);
    }
    @Override
    public int hitungHarga() {
        return 12000;
    }
}
public class progress {
    public static void main(String []args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Masukkan nama : ");
        String nama = input.nextLine();
        
        System.out.println("Masukkan jenisPS (PS4/PS5) : ");
        String jenis = input.nextLine();
    
        // POLYMORPHISM: variabel bertipe Rental, objeknya bisa Rental atau RentalPS5
        Rental dataRental;
        if (jenis.equalsIgnoreCase("PS5")) {
            dataRental = new RentalPS5();
        } else {
            dataRental = new Rental();
        }

        dataRental.setnama(nama);

        System.out.print("Masukkan lama bermain (jam): ");
        dataRental.setlama(input.nextInt());

        System.out.println("\n=== STRUK RENTAL PLAYSTATION ===");
        System.out.println("Nama        : " + dataRental.getnama());
        System.out.println("Jenis PS    : " + dataRental.getjenisPS());
        System.out.println("Lama        : " + dataRental.getlama() + " jam");
        // hitungTotal() -> hitungHarga() yang dipakai sesuai objek (PS4/PS5)
        System.out.println("Total bayar : Rp " + dataRental.hitungTotal());
    }
}