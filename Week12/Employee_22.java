package Week12;

import java.util.Scanner;

public class Employee_22 {

    // Mencari jam kerja terbanyak dalam satu hari untuk satu karyawan
    public static int findMaxHours(int[] hours) {
        int max = hours[0];
        for (int i = 1; i < hours.length; i++) {
            if (hours[i] > max) {
                max = hours[i];
            }
        }
        return max;
    }

    // Menentukan status lembur berdasarkan total jam kerja
    public static String determineOvertimeStatus(int totalHours) {
        if (totalHours > 40) {
            return "OVERTIME";
        }
        return "NO OVERTIME";
    }

    // Membaca angka bulat dari input (tidak valid dianggap -1)
    public static int readInt(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Number of employees: ");
        int n = readInt(sc);

        String[] names = new String[n];
        int[][] hours = new int[n][5];

        // Input data karyawan
        for (int i = 0; i < n; i++) {
            System.out.println("--- Employee #" + (i + 1) + " ---");
            System.out.print("Name: ");
            names[i] = sc.nextLine();

            for (int day = 0; day < 5; day++) {
                int value;
                do {
                    System.out.print("Hours for day " + (day + 1) + " (0-12): ");
                    value = readInt(sc);
                    if (value < 0 || value > 12) {
                        System.out.println("Invalid hours, please try again!");
                    }
                } while (value < 0 || value > 12);
                hours[i][day] = value;
            }
        }

        // Ringkasan per karyawan
        System.out.println();
        System.out.println("===== Summary per Employee =====");
        int[] dayTotals = new int[5];

        for (int i = 0; i < n; i++) {
            int total = 0;
            for (int day = 0; day < 5; day++) {
                total += hours[i][day];
                dayTotals[day] += hours[i][day];
            }

            int maxHours = findMaxHours(hours[i]);
            String status = determineOvertimeStatus(total);

            System.out.println(names[i] + " | Total: " + total
                    + " | Max in a day: " + maxHours + " | Status: " + status);
        }

        // Total per hari dan hari tersibuk
        System.out.println();
        System.out.println("===== Total Hours per Day =====");
        int busiestDay = 0;
        for (int day = 0; day < 5; day++) {
            System.out.println("Day " + (day + 1) + ": " + dayTotals[day]);
            if (dayTotals[day] > dayTotals[busiestDay]) {
                busiestDay = day;
            }
        }
        System.out.println("Highest total working hours: day " + (busiestDay + 1)
                + " (" + dayTotals[busiestDay] + " hours)");
    }
}
