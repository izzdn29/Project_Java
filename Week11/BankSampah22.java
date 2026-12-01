package Week11;

import java.util.Locale;
import java.util.Scanner;

public class BankSampah22 {

    // useLocale(Locale.US) supaya desimal ditulis dengan titik (2.5), bukan koma
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            do {
                System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
                setoran[i] = sc.nextDouble();
                if (setoran[i] < 0) {
                    System.out.println("Berat tidak boleh negatif.");
                }
            } while (setoran[i] < 0);
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + String.format(Locale.US, "%.2f", setoran[i]) + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    // Mengembalikan indeks setoran terbesar (-1 jika array kosong)
    static int nasabahTerbanyak(double[] setoran) {
        if (setoran.length == 0) {
            return -1;
        }
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        final double HARGA_PER_KG = 3000;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Jumlah nasabah harus lebih dari 0.");
            return;
        }

        double[] setoran = inputSetoran(n);

        System.out.println("\n=== Data Setoran ===");
        tampilSetoran(setoran);

        System.out.println("\nTotal setoran seluruh nasabah: "
                + String.format(Locale.US, "%.2f", totalSetoran(setoran)) + " kg");

        System.out.println("\n=== Saldo Nasabah (Rp3.000/kg) ===");
        for (int i = 0; i < n; i++) {
            double saldo = hitungSaldo(setoran[i], HARGA_PER_KG);
            System.out.println("Nasabah ke-" + (i + 1) + ": " + String.format(Locale.US, "Rp%,.0f", saldo));
        }

        int idx = nasabahTerbanyak(setoran);
        System.out.println("\nNasabah dengan setoran terbanyak: nasabah ke-" + (idx + 1)
                + " (" + String.format(Locale.US, "%.2f", setoran[idx]) + " kg)");

        sc.close();
    }
}
