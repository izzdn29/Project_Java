//Nama : Muhammad Izzuddin N
// NIM : 264107020245

package Quiz;

import java.util.Scanner;

public class KonsumsiBahanBakar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input kapasitas mesin
        System.out.print("Masukkan kapasitas mesin (liter): ");
        double kapasitasMesin = input.nextDouble();

        System.out.print("Masukkan kecepatan jalan kota (km/jam): ");
        double kecepatanKota = input.nextDouble();
        System.out.print("Masukkan durasi jalan kota (jam): ");
        double durasiKota = input.nextDouble();
        double konsumsiKota = (kecepatanKota * durasiKota / 100) * kapasitasMesin * 0.5;

        // Input perjalanan jalan tol
        System.out.print("Masukkan kecepatan jalan tol (km/jam): ");
        double kecepatanTol = input.nextDouble();
        System.out.print("Masukkan durasi jalan tol (jam): ");
        double durasiTol = input.nextDouble();
        double konsumsiTol = (kecepatanTol * durasiTol / 100) * kapasitasMesin * 0.3;

        System.out.print("Masukkan kecepatan daerah pegunungan (km/jam): ");
        double kecepatanPegunungan = input.nextDouble();
        System.out.print("Masukkan durasi daerah pegunungan (jam): ");
        double durasiPegunungan = input.nextDouble();
        double konsumsiPegunungan = (kecepatanPegunungan * durasiPegunungan / 100) * kapasitasMesin * 0.7;

        // Perhitungan Jarak dan Total Konsumsi
        double jarakKota = kecepatanKota * durasiKota;
        double jarakTol = kecepatanTol * durasiTol;
        double jarakPegunungan = kecepatanPegunungan * durasiPegunungan;
        double totalJarak = jarakKota + jarakTol + jarakPegunungan;
        double totalKonsumsi = konsumsiKota + konsumsiTol + konsumsiPegunungan;

        // Rata-rata konsumsi per km
        double rataRataKonsumsi = totalKonsumsi / totalJarak;

        // Target Harian
        System.out.print("Masukkan target bahan bakar harian (liter): ");
        double targetHarian = input.nextDouble();

        // Persentase target terpakai
        double persentaseTerpakai = (totalKonsumsi / targetHarian) * 100;

        // Menampilkan Hasil
        System.out.println();
        System.out.printf("Konsumsi jalan kota       : %.2f liter%n", konsumsiKota);
        System.out.printf("Konsumsi jalan tol        : %.2f liter%n", konsumsiTol);
        System.out.printf("Konsumsi daerah pegunungan: %.2f liter%n", konsumsiPegunungan);
        System.out.printf("Total jarak               : %.2f km%n", totalJarak);
        System.out.printf("Total konsumsi BBM        : %.2f liter%n", totalKonsumsi);
        System.out.printf("Rata-rata konsumsi per km : %.4f liter/km%n", rataRataKonsumsi);
        System.out.printf("Persentase target terpakai: %.2f%%%n", persentaseTerpakai);

        input.close();
    }
}