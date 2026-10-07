package Week2;
import java.util.Scanner;

public class StudiKasus1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double gaji_pokok, tunjangan_per_anak, gaji_bersih;
        int jumlah_anak;
        double prosentase_pensiun = 0.10;
        double potongan_pensiun, tunjangan_anak;

        System.out.print("Masukkan gaji pokok: ");
        gaji_pokok = sc.nextDouble();
        System.out.print("Masukkan tunjangan per anak: ");
        tunjangan_per_anak = sc.nextDouble();
        System.out.print("Masukkan jumlah anak: ");
        jumlah_anak = sc.nextInt();

        potongan_pensiun = prosentase_pensiun * gaji_pokok;
        tunjangan_anak = jumlah_anak * tunjangan_per_anak;
        gaji_bersih = gaji_pokok - potongan_pensiun + tunjangan_anak;

        System.out.println("Potongan pensiun\t: " + potongan_pensiun);
        System.out.println("Tunjangan anak\t\t: " + tunjangan_anak);
        System.out.println("Gaji bersih\t\t: " + gaji_bersih);

        sc.close();
    }
}