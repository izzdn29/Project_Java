package Week11;

import java.util.Locale;
import java.util.Scanner;

// Soal 3a: data tetap (4 layanan x 6 hari)  -> pilih mode 1
// Soal 3b: jumlah layanan/hari/nama/harga dari input -> pilih mode 2
// Semua fungsi memakai ukuran array (length), jadi berlaku untuk kedua mode.
public class RekapLaundry22 {

    static Scanner sc = new Scanner(System.in);

    static int bacaInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa bilangan bulat.");
            }
        }
    }

    static int bacaPositif(String prompt) {
        int nilai;
        do {
            nilai = bacaInt(prompt);
            if (nilai <= 0) {
                System.out.println("Nilai harus lebih dari 0.");
            }
        } while (nilai <= 0);
        return nilai;
    }

    // Menginputkan berat cucian tiap layanan untuk tiap hari
    static void inputData(String[] layanan, String[] hari, int[][] data) {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = bacaInt("Berat " + layanan[i] + " " + hari[j] + " (kg): ");
            }
        }
    }

    static int[][] dataSoal() {
        return new int[][]{
            {12, 15, 10, 18, 20, 25},
            {20, 18, 22, 15, 30, 35},
            {8, 5, 10, 7, 6, 12},
            {3, 6, 2, 5, 8, 10}
        };
    }

    static void tampilTabel(String[] layanan, int[] harga, String[] hari, int[][] data) {
        System.out.printf("%-14s%-10s", "Layanan", "Harga/kg");
        for (String h : hari) {
            System.out.printf("%-10s", h);
        }
        System.out.printf("%-8s%n", "Total");

        for (int i = 0; i < data.length; i++) {
            System.out.printf(Locale.US, "%-14s%-10d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.printf("%-8d%n", totalPerLayanan(data, i));
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(String[] layanan, int[][] data) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("Layanan dengan total cucian tertinggi: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    static int totalPerHari(int[][] data, int idxHari) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i][idxHari];
        }
        return total;
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        for (int j = 1; j < data[0].length; j++) {
            if (totalPerHari(data, j) > totalPerHari(data, idxMax)) {
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void tampilPendapatan(String[] layanan, int[] harga, int[][] data) {
        long totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            long pendapatan = (long) totalPerLayanan(data, i) * harga[i];
            totalPendapatan += pendapatan;
            System.out.println(String.format(Locale.US, "%-14s: Rp%,d", layanan[i], pendapatan));
        }
        System.out.println(String.format(Locale.US, "%-14s: Rp%,d", "TOTAL", totalPendapatan));
    }

    public static void main(String[] args) {
        System.out.println("=== REKAP LAUNDRY PAK RUDI ===");
        System.out.println("1. Data sesuai soal (4 layanan, 6 hari)  [soal 3a]");
        System.out.println("2. Jumlah layanan & hari dari input       [soal 3b]");
        int mode;
        do {
            mode = bacaInt("Pilih mode (1/2): ");
        } while (mode != 1 && mode != 2);

        String[] layanan;
        int[] harga;
        String[] hari;
        int[][] data;

        if (mode == 1) {
            layanan = new String[]{"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
            harga = new int[]{6000, 8000, 5000, 12000};
            hari = new String[]{"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
            data = new int[layanan.length][hari.length];

            System.out.print("Isi berat cucian dari keyboard? (y = input manual, n = pakai data soal): ");
            if (sc.nextLine().trim().equalsIgnoreCase("y")) {
                inputData(layanan, hari, data);
            } else {
                data = dataSoal();
            }
        } else {
            int jumlahLayanan = bacaPositif("Jumlah layanan: ");
            int jumlahHari = bacaPositif("Jumlah hari: ");

            layanan = new String[jumlahLayanan];
            harga = new int[jumlahLayanan];
            hari = new String[jumlahHari];
            data = new int[jumlahLayanan][jumlahHari];

            for (int i = 0; i < jumlahLayanan; i++) {
                System.out.print("Nama layanan ke-" + (i + 1) + ": ");
                layanan[i] = sc.nextLine().trim();
                harga[i] = bacaPositif("Harga per kg " + layanan[i] + ": ");
            }
            for (int j = 0; j < jumlahHari; j++) {
                hari[j] = "Hari ke-" + (j + 1);
            }
            inputData(layanan, hari, data);
        }

        System.out.println("\n=== Tabel Berat Cucian (kg) ===");
        tampilTabel(layanan, harga, hari, data);

        System.out.println();
        tampilLayananTertinggi(layanan, data);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari] + " (" + totalPerHari(data, idxHari) + " kg)");

        System.out.println("\n=== Pendapatan ===");
        tampilPendapatan(layanan, harga, data);

        sc.close();
    }
}
