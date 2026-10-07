package Week3;
import java.util.Scanner;

public class MenghitungLuasPersegiPanjang22 {
    public static void main(String[] args) {
        int panjang, lebar, luas;
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan panjang: ");
        panjang = sc.nextInt();

        System.out.print("Masukkan lebar: ");
        lebar = sc.nextInt();

        sc.close();

        luas = panjang * lebar;
        System.out.println("Luas persegi panjang adalah: " + luas);



        
    }
}
