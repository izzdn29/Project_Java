package Week2;
import java.util.Scanner;

public class Bank22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jml_tabungan_awal, lama_menabung;
        double jml_tabungan_akhir, bunga, prosentase_bunga = 0.02; 

        System.out.println("Masukkan jumlah tabungan anda :   ");
        jml_tabungan_awal = sc.nextInt();
        System.out.println("Masukkan lama menabung (dalam bulan) :   ");
        lama_menabung = sc.nextInt();
        sc.close();

        bunga = lama_menabung * prosentase_bunga * jml_tabungan_awal;
        System.out.println("Bunga yang anda dapatkan adalah : " + bunga);

        jml_tabungan_akhir = jml_tabungan_awal + bunga;
        System.out.println("Jumlah tabungan akhir anda adalah : " + jml_tabungan_akhir);
  
    }
}
