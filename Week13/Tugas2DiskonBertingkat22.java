package Week13;

import java.util.Scanner;

public class Tugas2DiskonBertingkat22 {

    static double hitungDiskonBertingkat(double harga, int tahapSaatIni, int totalTahap) {
        if (tahapSaatIni > totalTahap) {
            return harga;
        }
        double hargaSetelahDiskon = harga * 0.90;
        System.out.printf("Harga setelah diskon tahap %d: Rp%.2f%n", tahapSaatIni, hargaSetelahDiskon);
        return hitungDiskonBertingkat(hargaSetelahDiskon, tahapSaatIni + 1, totalTahap);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int jumlahTahap = sc.nextInt();

        double hargaAkhir = hitungDiskonBertingkat(hargaAwal, 1, jumlahTahap);
        System.out.printf("Harga akhir: Rp%.2f%n", hargaAkhir);

        sc.close();
    }
}
