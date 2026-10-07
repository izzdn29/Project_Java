package Week3;
import java.util.Scanner;

public class HitungBiayaCetak22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahLembar;
        double biayaCetak, totalBiaya;

        System.out.print("Masukkan jumlah lembar dokumen: ");
        jumlahLembar = sc.nextInt();
        sc.close();

        biayaCetak = 500 * jumlahLembar;
        totalBiaya = biayaCetak + 5000;

        System.out.println("Total biaya yang harus dibayar adalah Rp. " + totalBiaya);
    }
}