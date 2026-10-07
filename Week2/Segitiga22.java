package Week2;
import java.util.Scanner;

public class Segitiga22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int alas, tinggi;
        float luas;

        System.out.println("Masukkan alas :   ");
        alas = sc .nextInt(); 
        System.out.println("Masukkan Tinggi :   ");
        tinggi = sc.nextInt();
        sc.close();

        luas = 0.5f * alas * tinggi;
        System.out.println("Luas Segitiga adalah: " + luas);
  
    }
} 