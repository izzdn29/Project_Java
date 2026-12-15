package Week13;

import java.util.Scanner;

public class Tugas1DeretGenap22 {

    static int jumlahGenapRekursif(int n) {
        if (n == 1) {
            System.out.print("2");
            return 2;
        } else {
            int hasilSebelumnya = jumlahGenapRekursif(n - 1);
            int sukuKeN = 2 * n;
            System.out.print(" + " + sukuKeN);
            return hasilSebelumnya + sukuKeN;
        }
    }

    static int jumlahGenapIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int sukuKeI = 2 * i;
            System.out.print(sukuKeI);
            if (i < n) {
                System.out.print(" + ");
            }
            total += sukuKeI;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        System.out.println("Rekursif:");
        int totalRekursif = jumlahGenapRekursif(n);
        System.out.println(" = " + totalRekursif);

        System.out.println("Iteratif:");
        int totalIteratif = jumlahGenapIteratif(n);
        System.out.println(" = " + totalIteratif);

        sc.close();
    }
}
