package Week3;
import java.util.Scanner;   

public class MenghitungTotalBayar22 {
    public static void main(String[] args) {
    double harga;
    double potongan, jml_bayar;
    double diskon = 0.15;
    Scanner sc = new Scanner(System.in);

    System.out.print("Masukkan harga barang: ");
    harga = sc.nextDouble();
    sc.close();

    potongan = diskon * harga;
    jml_bayar = harga - potongan;

    System.out.println("Jumlah yang harus anda bayar adalah: " + jml_bayar);

}
}
