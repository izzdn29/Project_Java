package Week3;
import java.util.Scanner;

public class HitungCicilanLaptop22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double harga, uangMuka, sisaHarga, bunga, totalBunga, totalBayar, cicilan;
        int lamaCicilan;

        System.out.print("Masukkan harga laptop: ");
        harga = sc.nextDouble();
        System.out.print("Masukkan uang muka: ");
        uangMuka = sc.nextDouble();
        System.out.print("Masukkan lama cicilan (bulan): ");
        lamaCicilan = sc.nextInt();
        sc.close();

        sisaHarga = harga - uangMuka;
        bunga = 0.02 * sisaHarga;
        totalBunga = bunga * lamaCicilan;
        totalBayar = sisaHarga + totalBunga;
        cicilan = totalBayar / lamaCicilan;

        System.out.println("Cicilan per bulan adalah Rp. " + cicilan);
    }
}