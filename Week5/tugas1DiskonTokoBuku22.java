package Week5;
import java.util.Scanner;

public class tugas1DiskonTokoBuku22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Program mengasumsikan hari ini hari Rabu (hari diskon toko buku)
        System.out.print("Masukkan jenis buku (kamus/novel/lainnya): ");
        String jenis = sc.nextLine().trim();
        System.out.print("Masukkan jumlah buku: ");
        int jumlah = sc.nextInt();
        System.out.print("Masukkan harga per buku: Rp");
        double harga = sc.nextDouble();

        if (jumlah > 0 && harga > 0) {
            double persenDiskon;

            if (jenis.equalsIgnoreCase("kamus")) {
                if (jumlah > 2) {
                    persenDiskon = 12;
                } else {
                    persenDiskon = 10;
                }
            } else if (jenis.equalsIgnoreCase("novel")) {
                if (jumlah > 3) {
                    persenDiskon = 9;
                } else {
                    persenDiskon = 8;
                }
            } else {
                if (jumlah > 3) {
                    persenDiskon = 5;
                } else {
                    persenDiskon = 0;
                }
            }

            double totalBelanja = harga * jumlah;
            double jumlahDiskon = totalBelanja * persenDiskon / 100;
            double totalBayar = totalBelanja - jumlahDiskon;

            System.out.printf("Diskon       : %.0f%%%n", persenDiskon);
            System.out.printf("Jumlah diskon: Rp%.0f%n", jumlahDiskon);
            System.out.printf("Total bayar  : Rp%.0f%n", totalBayar);
        } else {
            System.out.println("Input tidak valid: jumlah dan harga buku harus lebih dari 0");
        }
    }
}
