package Week4;
import java.util.Scanner;

public class TugasParkir22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Tarif Parkir Motor Mall ---");
        System.out.print("Masukkan lama parkir (jam): ");
        int jam = sc.nextInt();

        int tarifDasar = 2000;
        int tarif;

        if (jam <= 2) {
            tarif = tarifDasar;
        } else {
            tarif = tarifDasar + (jam - 2) * 1000;
        }

        System.out.println("Total tarif parkir: Rp " + tarif);
    }
}
