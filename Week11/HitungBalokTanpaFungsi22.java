package Week11;

import java.util.Scanner;

// Versi TANPA fungsi (untuk perbandingan dengan HitungBalok22)
public class HitungBalokTanpaFungsi22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = input.nextInt();

        System.out.println("Masukkan lebar");
        l = input.nextInt();

        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        L = p * l;
        System.out.println("Luas persegi panjang adalah " + L);
        vol = p * l * t;
        System.out.println("Volume balok adalah " + vol);

        // Luas permukaan: rumus harus ditulis ulang untuk tiap balok
        int luasPermukaan = 2 * (p * l + p * t + l * t);
        System.out.println("Luas permukaan balok adalah " + luasPermukaan);

        // Balok ke-2 dan ke-3 harus menyalin rumus yang sama
        int p2 = 6, l2 = 2, t2 = 3;
        System.out.println("Balok 2: luas permukaan " + (2 * (p2 * l2 + p2 * t2 + l2 * t2))
                + ", volume " + (p2 * l2 * t2));
        int p3 = 10, l3 = 5, t3 = 2;
        System.out.println("Balok 3: luas permukaan " + (2 * (p3 * l3 + p3 * t3 + l3 * t3))
                + ", volume " + (p3 * l3 * t3));

        input.close();
    }
}
