package Week13;

import java.util.Scanner;

public class Percobaan3 {

    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return (1.11 * hitungLaba(saldo, tahun - 1));
        }
    }

    static double hitungLabaDinamis(double saldo, int tahun, double persenLaba) {
        if (tahun == 0) {
            return (saldo);
        } else {
            double faktorLaba = 1 + (persenLaba / 100.0);
            return (faktorLaba * hitungLabaDinamis(saldo, tahun - 1, persenLaba));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal;
        int tahun;

        System.out.print("Jumlah saldo awal : ");
        saldoAwal = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun) : ");
        tahun = sc.nextInt();

        System.out.print("Jumlah saldo setelah " + tahun + " tahun (laba 11%): ");
        System.out.println(hitungLaba(saldoAwal, tahun));

        System.out.println("Saldo setelah " + tahun + " tahun (laba 5%) : " + hitungLabaDinamis(saldoAwal, tahun, 5));
        System.out.println("Saldo setelah " + tahun + " tahun (laba 10%): " + hitungLabaDinamis(saldoAwal, tahun, 10));

        sc.close();
    }
}
