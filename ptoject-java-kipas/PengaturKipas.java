import java.util.Scanner;

public class PengaturKipas {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double suhu;
        String kecepatan;

        System.out.println("==================================");
        System.out.println(" SISTEM PENGATURAN KECEPATAN KIPAS");
        System.out.println("       BERDASARKAN SUHU RUANG");
        System.out.println("==================================");

        System.out.print("Masukkan suhu ruangan (C): ");
        suhu = input.nextDouble();

        if (suhu < 20) {
            kecepatan = "Mati";
        } else if (suhu < 25) {
            kecepatan = "Rendah";
        } else if (suhu < 30) {
            kecepatan = "Sedang";
        } else {
            kecepatan = "Tinggi";
        }

        System.out.println("\n--------- HASIL PENGATURAN ---------");
        System.out.println("Suhu Ruangan : " + suhu + " C");
        System.out.println("Kecepatan Kipas : " + kecepatan);

        System.out.println("-----------------------------------");
        System.out.println("Pengaturan kipas selesai.");

        input.close();
    }
}
