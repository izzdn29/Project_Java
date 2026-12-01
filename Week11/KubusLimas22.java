package Week11;

import java.util.Locale;
import java.util.Scanner;

public class KubusLimas22 {

    static int luasPersegi(int s) {
        return s * s;
    }

    static int volumeKubus(int s) {
        return luasPersegi(s) * s;
    }

    static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s); // memanggil luasPersegi
    }

    // Bagi dengan 3.0 (bukan 3) agar hasil tidak terpotong
    static double volumeLimasPersegi(int s, int t) {
        return luasPersegi(s) * t / 3.0;
    }

    static int bacaInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa bilangan bulat.");
            }
        }
    }

    static void tampilMenu() {
        System.out.println("\n===== MENU KUBUS & LIMAS =====");
        System.out.println("1. Luas persegi");
        System.out.println("2. Volume kubus");
        System.out.println("3. Luas permukaan kubus");
        System.out.println("4. Volume limas persegi");
        System.out.println("0. Keluar");
        System.out.println("==============================");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            tampilMenu();
            pilihan = bacaInt(sc, "Pilih menu: ");

            switch (pilihan) {
                case 1: {
                    int s = bacaInt(sc, "Masukkan sisi: ");
                    System.out.println("Luas persegi = " + luasPersegi(s));
                    break;
                }
                case 2: {
                    int s = bacaInt(sc, "Masukkan sisi: ");
                    System.out.println("Volume kubus = " + volumeKubus(s));
                    break;
                }
                case 3: {
                    int s = bacaInt(sc, "Masukkan sisi: ");
                    System.out.println("Luas permukaan kubus = " + luasPermukaanKubus(s));
                    break;
                }
                case 4: {
                    int s = bacaInt(sc, "Masukkan sisi alas: ");
                    int t = bacaInt(sc, "Masukkan tinggi: ");
                    System.out.println(String.format(Locale.US, "Volume limas persegi = %.2f", volumeLimasPersegi(s, t)));
                    break;
                }
                case 0:
                    System.out.println("Terima kasih, program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilihan != 0);

        sc.close();
    }
}
