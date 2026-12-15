package Week12;

import java.util.Scanner;

public class Internet22 {

    // Menghitung rata-rata kecepatan dari tes yang berhasil saja
    public static double calculateAverage(double[] testResults, int failedCount) {
        double total = 0;
        int successCount = testResults.length - failedCount;

        for (double value : testResults) {
            total += value;
        }

        if (successCount == 0) {
            return 0;
        }
        return total / successCount;
    }

    // Menentukan status berdasarkan rata-rata kecepatan
    public static String determineStatus(double average) {
        if (average >= 20) {
            return "ACCEPTABLE";
        }
        return "NOT ACCEPTABLE";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] testResults = new double[5];
        int failedCount = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Test #" + (i + 1) + " (Mbps): ");
            testResults[i] = sc.nextDouble();
            if (testResults[i] == 0) {
                failedCount++;
            }
        }

        double average = calculateAverage(testResults, failedCount);
        String status = determineStatus(average);

        System.out.println("Failed tests: " + failedCount);
        System.out.printf("Average of successful tests: %.1f Mbps%n", average);
        System.out.println("Status: " + status);
    }
}
