package Week12;

import java.util.Scanner;

public class StudentGrade22 {

    // Menghitung nilai akhir (FG)
    public static double calculateFinalGrade(double quiz, double midterm,
                                             double finalExam, double avgAssignment) {
        return (35 * quiz + 15 * midterm + 30 * finalExam + 20 * avgAssignment) / 100;
    }

    // Menentukan status kelulusan
    public static String determineStatus(double finalGrade) {
        if (finalGrade > 50) {
            return "PASS";
        }
        return "FAIL";
    }

    // Membaca nilai 0-100, diulang sampai valid
    public static double readScore(Scanner sc, String label) {
        double score;
        while (true) {
            System.out.print(label + " (0-100): ");
            try {
                score = Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                score = -1;
            }
            if (score >= 0 && score <= 100) {
                return score;
            }
            System.out.println("Invalid score, please try again!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalStudents = 0;
        int passCount = 0;
        int failCount = 0;
        String again;

        do {
            System.out.println("--- Student #" + (totalStudents + 1) + " ---");
            System.out.print("Name: ");
            String name = sc.nextLine();

            double quiz = readScore(sc, "Quiz");
            double midterm = readScore(sc, "Midterm");
            double finalExam = readScore(sc, "Final Exam");

            double assignmentTotal = 0;
            for (int i = 1; i <= 5; i++) {
                assignmentTotal += readScore(sc, "Assignment " + i);
            }
            double avgAssignment = assignmentTotal / 5;

            double finalGrade = calculateFinalGrade(quiz, midterm, finalExam, avgAssignment);
            String status = determineStatus(finalGrade);

            System.out.printf("%s | FG: %.2f | Status: %s%n", name, finalGrade, status);

            totalStudents++;
            if (status.equals("PASS")) {
                passCount++;
            } else {
                failCount++;
            }

            System.out.print("Add another student? (y/n): ");
            again = sc.nextLine().trim();
        } while (again.equalsIgnoreCase("y"));

        System.out.println();
        System.out.println("===== Class Summary =====");
        System.out.println("Number of students: " + totalStudents);
        System.out.println("Passed: " + passCount);
        System.out.println("Failed: " + failCount);
    }
}
