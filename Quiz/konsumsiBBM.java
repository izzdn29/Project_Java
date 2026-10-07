// Name : Muhammad Izzuddin Nur N.
// NIm : 264107020245

package Quiz;

import java.util.Scanner;

public class konsumsiBBM {
    public static void main(String[] args) {
        double kapasitasMesin;
        double durasi;
        double kecepatan;
        double konsumsiBBM;
        double faktorSegmen = 0;
        Scanner sc = new Scanner(System.in);

        System.out.println("Masukkan segmen lingkungan (kota/jalanRaya/pegunungan): ");     
        String segmenLingkungan = sc.nextLine().trim();
        if (segmenLingkungan.equals("kota")) {      
            faktorSegmen = 0.5;     // Faktor konsumsi BBM untuk segmen kota
        } else if (segmenLingkungan.equals("jalanRaya")) {
            faktorSegmen = 0.3;     // Faktor konsumsi BBM untuk segmen jalan raya
        } else if (segmenLingkungan.equals("pegunungan")) {
            faktorSegmen = 0.7;     // Faktor konsumsi BBM untuk segmen pegunungan
        }

        System.out.println("Masukkan kapasitas mesin (cc): ");      // Meminta input kapasitas mesin dari pengguna
        kapasitasMesin = sc.nextDouble();
        System.out.println("Masukkan durasi perjalanan (jam): ");
        durasi = sc.nextDouble();
        System.out.println("Masukkan kecepatan rata-rata (km/jam): ");
        kecepatan = sc.nextDouble();

        konsumsiBBM = (kecepatan * durasi / 100)  * kapasitasMesin * faktorSegmen;

        System.out.println(
                "Konsumsi BBM yang diperlukan adalah: "  + konsumsiBBM + " liter");

        sc.close();
    }
}