package Week3;
import java.util.Scanner;

public class GajiKaryawan22 {
    public static void main(String[] args) {

        int gajiPokok;
        double bonus, totGaji;
        double tunTransport = 600000;
        double tunMkn = 400000;
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan gaji pokok: ");
        gajiPokok = sc.nextInt();
        sc.close();

        bonus = 0.05 * gajiPokok;
        totGaji = gajiPokok + tunTransport + tunMkn + bonus;

        System.out.println("Bonus bulanan anda adalah Rp. " + bonus);
        System.out.println("Gaji yang diterima adalah Rp. " + (int) totGaji);

    }
}
