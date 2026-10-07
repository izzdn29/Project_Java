package Week2;
import java.util.Scanner;

public class StudiKasus2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int lebar_tanah, panjang_tanah, sisi_taman;
        double diameter_kolam;
        double jari_jari, luas_tanah, luas_kolam, luas_taman, luas_tidak_terpakai;

        System.out.print("Masukkan lebar tanah: ");
        lebar_tanah = sc.nextInt();
        System.out.print("Masukkan panjang tanah: ");
        panjang_tanah = sc.nextInt();
        System.out.print("Masukkan diameter kolam: ");
        diameter_kolam = sc.nextDouble();
        System.out.print("Masukkan sisi taman: ");
        sisi_taman = sc.nextInt();

        jari_jari = diameter_kolam / 2;
        luas_tanah = panjang_tanah * lebar_tanah;
        luas_kolam = Math.PI * jari_jari * jari_jari;
        luas_taman = sisi_taman * sisi_taman;
        luas_tidak_terpakai = luas_tanah - luas_kolam - luas_taman;

        System.out.println("Luas tanah\t\t\t: " + luas_tanah + " m2");
        System.out.println("Luas kolam ikan\t\t\t: " + luas_kolam + " m2");
        System.out.println("Luas taman bunga\t\t: " + luas_taman + " m2");
        System.out.println("Luas tanah tidak terpakai\t: " + luas_tidak_terpakai + " m2");

        sc.close();
    }
}