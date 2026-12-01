package Week11;

import java.util.Scanner;

public class HitungBalok22 {

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    // Luas permukaan balok = 2 * (p*l + p*t + l*t), memanfaatkan hitungLuas
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    static void tampilBalok(int p, int l, int t) {
        System.out.println("Balok " + p + " x " + l + " x " + t);
        System.out.println("  Luas alas       : " + hitungLuas(p, l));
        System.out.println("  Volume          : " + hitungVolume(t, p, l));
        System.out.println("  Luas permukaan  : " + hitungLuasPermukaanBalok(p, l, t));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = input.nextInt();

        System.out.println("Masukkan lebar");
        l = input.nextInt();

        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas Persegi Panjang adalah " + L);

        vol = hitungVolume(t, p, l);
        System.out.println("Volume Balok adalah " + vol);

        System.out.println("Luas Permukaan Balok adalah " + hitungLuasPermukaanBalok(p, l, t));

        // 3 balok dengan ukuran berbeda
        System.out.println("\n=== 3 balok dengan ukuran berbeda ===");
        tampilBalok(4, 3, 5);
        tampilBalok(6, 2, 3);
        tampilBalok(10, 5, 2);

        input.close();
    }
}
