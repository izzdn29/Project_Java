# Laporan Praktikum Pertemuan 15 (Week12)

**Mata Kuliah:** Programming Fundamentals 2026
**Topik:** Array 1 Dimensi, Array 2 Dimensi, dan Fungsi

## Tujuan

- Mengulas konsep array satu dimensi, array dua dimensi, dan fungsi pada Java.
- Memilih struktur array yang tepat (1D atau 2D) sesuai kebutuhan studi kasus.
- Memisahkan logika program ke dalam fungsi yang dipanggil dari `main`.

## Struktur Folder

```
Week12/
├── Laporan_Week12.md
├── Internet22.java
├── Employee_22.java
├── StudentGrade22.java
└── images/
    ├── Internet22_1_Acceptable.png
    ├── Internet22_2_NotAcceptable.png
    ├── Internet22_3_AllFailed.png
    ├── Employee_22_1_Summary.png
    └── StudentGrade22_1_Summary.png
```

> Semua file memakai `package Week12;`. Angka **22** pada nama file adalah nomor absen (sesuai pola `Week4.PemilihanIf22` pada screenshot sebelumnya). Ganti jika nomor absen berbeda (nama file dan nama class harus ikut diganti).

---

## Tugas 1: Evaluasi Kecepatan Internet untuk Satu Pelanggan

**Struktur data:** array 1D `double[5]` untuk menyimpan lima hasil tes.

**Alur program:**

1. Input lima hasil tes ke array, hitung jumlah tes gagal (nilai 0).
2. `calculateAverage(testResults, failedCount)` menghitung rata-rata dari tes yang berhasil saja (jika semua gagal, hasilnya 0).
3. `determineStatus(average)` mengembalikan `ACCEPTABLE` jika rata-rata >= 20, selain itu `NOT ACCEPTABLE`.

### Source Code: `Internet22.java`

```java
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
```

### Output

**Skenario 1:** contoh dari jobsheet (25, 0, 30, 20, 0): gagal 2, rata-rata (25+30+20)/3 = 25.0, status ACCEPTABLE.

![Output Internet22 skenario 1](images/Internet22_1_Acceptable.png)

**Skenario 2:** rata-rata di bawah 20 (10, 0, 15, 12, 0): rata-rata (10+15+12)/3 = 12.3, status NOT ACCEPTABLE.

![Output Internet22 skenario 2](images/Internet22_2_NotAcceptable.png)

**Skenario 3:** semua tes gagal (0, 0, 0, 0, 0): rata-rata dianggap 0, status NOT ACCEPTABLE.

![Output Internet22 skenario 3](images/Internet22_3_AllFailed.png)

---

## Tugas 2: Rekap Jam Kerja Beberapa Karyawan

**Struktur data:** array 2D `int[jumlahKaryawan][5]` (baris = karyawan, kolom = hari), ditambah array `String[]` untuk nama.

**Alur program:**

1. Input jumlah karyawan, lalu nama dan jam kerja hari 1 sampai 5 tiap karyawan.
2. Jam kerja harus 0 sampai 12. Jika tidak valid, tampil `Invalid hours, please try again!` dan diminta ulang pada hari yang sama.
3. `findMaxHours(hours[i])` mengembalikan jam kerja terbanyak dalam satu hari.
4. `determineOvertimeStatus(total)` mengembalikan `OVERTIME` jika total > 40, selain itu `NO OVERTIME`.
5. Setelah semua karyawan diproses, ditampilkan total jam kerja per hari dan hari dengan total tertinggi.

### Source Code: `Employee_22.java`

```java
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
```

### Output

Data uji sama dengan contoh jobsheet (Sari: 8 9 10 8 9, Joko: 7 8 8 6 8). Pada hari ke-3 Sari sengaja diisi `13` untuk menunjukkan validasi jam kerja.

![Output Employee_22](images/Employee_22_1_Summary.png)

**Penjelasan hasil:** Sari total 44 (max 10, OVERTIME), Joko total 37 (max 8, NO OVERTIME). Total per hari: 15, 17, 18, 14, 17, sehingga hari tertinggi adalah hari ke-3.

---

## Tugas 3: Rekap Nilai Mahasiswa Menggunakan Fungsi

**Struktur data:** variabel biasa untuk satu mahasiswa; jumlah mahasiswa tidak tetap sehingga memakai perulangan `do-while` dengan pertanyaan `Add another student? (y/n):`.

**Alur program:**

1. Input nama, nilai Quiz, Midterm, Final Exam, dan 5 nilai Assignment (0 sampai 100, diulang jika tidak valid melalui fungsi bantu `readScore`).
2. `calculateFinalGrade(quiz, midterm, finalExam, avgAssignment)` menghitung FG = 35% Quiz + 15% Midterm + 30% Final Exam + 20% rata-rata Assignment.
3. `determineStatus(finalGrade)` mengembalikan `PASS` jika FG > 50, selain itu `FAIL`.
4. Di akhir ditampilkan jumlah mahasiswa, jumlah lulus, dan jumlah tidak lulus.

### Source Code: `StudentGrade22.java`

```java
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
```

### Output

Data uji:

| Mahasiswa | Quiz | Midterm | Final | Assignment 1 sampai 5 | FG | Status |
|---|---|---|---|---|---|---|
| Andi Pratama | 80 | 70 | 75 | 90, 85, 80, 95, 100 (rata-rata 90) | 79.00 | PASS |
| Budi Santoso | 40 | 50 (sempat salah input 105) | 45 | 60, 50, 40, 55, 45 (rata-rata 50) | 45.00 | FAIL |
| Citra Dewi | 50 | 50 | 50 | 50, 50, 50, 50, 50 (rata-rata 50) | 50.00 | FAIL (FG = 50, bukan > 50) |

![Output StudentGrade22](images/StudentGrade22_1_Summary.png)

---


## Kesimpulan

- Array 1D cocok untuk data satu entitas dengan beberapa nilai (hasil tes satu pelanggan).
- Array 2D cocok untuk data banyak entitas dengan atribut berulang (karyawan x hari), sehingga total per baris dan per kolom mudah dihitung.
- Memisahkan logika ke fungsi (`calculateAverage`, `determineStatus`, `findMaxHours`, `determineOvertimeStatus`, `calculateFinalGrade`) membuat `main` lebih ringkas dan fungsi dapat diuji dan dipakai ulang.
