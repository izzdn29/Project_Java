package Week5;
import java.util.Scanner;

public class tugas2SeleksiAsisten22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Apakah mahasiswa aktif? (true/false): ");
        boolean aktif = sc.nextBoolean();
        System.out.print("Apakah sedang disanksi akademik? (true/false): ");
        boolean disanksi = sc.nextBoolean();
        System.out.print("Nilai Dasar Pemrograman: ");
        int nilaiDasPro = sc.nextInt();
        System.out.print("Punya sertifikat kompetensi pemrograman? (true/false): ");
        boolean sertifikat = sc.nextBoolean();

        if (aktif && !disanksi) {
            if (nilaiDasPro >= 80 || sertifikat) {
                System.out.print("Lolos administrasi. Masukkan nilai wawancara: ");
                int nilaiWawancara = sc.nextInt();
                if (nilaiWawancara >= 75) {
                    System.out.println("Selamat! Anda diterima sebagai asisten praktikum");
                } else {
                    System.out.println("Gagal wawancara: nilai wawancara kurang dari 75");
                }
            } else {
                System.out.println("Gagal: nilai Dasar Pemrograman kurang dari 80 dan tidak memiliki sertifikat kompetensi");
            }
            } else {
            if (!aktif && disanksi) {
                System.out.println("Gagal: mahasiswa tidak aktif dan sedang mendapat sanksi akademik");
            } else if (!aktif) {
                System.out.println("Gagal: mahasiswa tidak berstatus aktif");
            } else {
                System.out.println("Gagal: mahasiswa sedang mendapat sanksi akademik");
            }
        }
    }
}
