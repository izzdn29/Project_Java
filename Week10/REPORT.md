# JOBSHEET 11 - Array 2 Dimensi

**Identitas Mahasiswa:**
* **Nama:** Muhammad Izzuddin Nur N.
* **NIM:** 264107020245
* **Kelas / No. Presensi:** 1I / 22

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mendeklarasikan, menginstansiasi, dan menginisialisasi array 2 dimensi dalam bahasa Java.
2. Mengakses dan mengisi elemen array 2 dimensi menggunakan indeks baris dan kolom.
3. Memproses array 2 dimensi dengan nested loop, baik for maupun foreach.
4. Membuat array 2 dimensi dengan panjang baris yang berbeda (*jagged array*).
5. Menghitung nilai rata-rata per baris dan per kolom pada studi kasus nyata.

---

## 2: PRAKTIKUM

### 2.1 Percobaan 1: Deklarasi, Inisialisasi, dan Menampilkan Array 2 Dimensi

Pada percobaan ini dibuat program yang menyimpan nama penonton bioskop mini. Ruangan memiliki 4 baris dan 2 kolom kursi.

#### 2.1.1 Kode Program Java
```java
package Week10;

public class Bioskop22 {
    public static void main(String[] args) {

        String[][] penonton = new String[4][2];

        penonton[0][0] = "Amin";
        penonton[0][1] = "Bena";
        penonton[1][0] = "Candra";
        penonton[1][1] = "Dela";
        penonton[2][0] = "Eka";
        penonton[2][1] = "Farhan";
        penonton[3][0] = "Gisel";
        penonton[3][1] = "Hana";

        System.out.printf("%s \t %s\n", penonton[0][0], penonton[0][1]);
        System.out.printf("%s \t %s\n", penonton[1][0], penonton[1][1]);
        System.out.printf("%s \t %s\n", penonton[2][0], penonton[2][1]);
        System.out.printf("%s \t %s\n", penonton[3][0], penonton[3][1]);

        // Pertanyaan 4: panjang array dan panjang tiap baris
        System.out.println("\n--- Pertanyaan 4 ---");
        System.out.println(penonton.length);
        System.out.println(penonton[0].length);
        System.out.println(penonton[1].length);
        System.out.println(penonton[2].length);
        System.out.println(penonton[3].length);

        // Pertanyaan 6: panjang tiap baris dengan for loop
        System.out.println("\n--- Pertanyaan 6 (for) ---");
        System.out.println(penonton.length);
        for (int i = 0; i < penonton.length; i++) {
            System.out.println("Panjang baris ke-" + (i + 1) + ": " + penonton[i].length);
        }

        // Pertanyaan 7: panjang tiap baris dengan foreach loop
        System.out.println("\n--- Pertanyaan 7 (foreach) ---");
        System.out.println(penonton.length);
        for (String[] barisPenonton : penonton) {
            System.out.println("Panjang baris: " + barisPenonton.length);
        }

        // Pertanyaan 8: penonton baris ke-3 dengan for loop
        System.out.println("\n--- Pertanyaan 8 (for) ---");
        System.out.println("Penonton pada baris ke-3: ");
        for (int i = 0; i < penonton[2].length; i++) {
            System.out.println(penonton[2][i]);
        }

        // Pertanyaan 9: penonton baris ke-3 dengan foreach loop
        System.out.println("\n--- Pertanyaan 9 (foreach) ---");
        System.out.println("Penonton pada baris ke-3: ");
        for (String i : penonton[2]) {
            System.out.println(i);
        }

        // Pertanyaan 10: penonton setiap baris dengan String.join()
        System.out.println("\n--- Pertanyaan 10 (String.join) ---");
        for (int i = 0; i < penonton.length; i++) {
            System.out.println("Penonton pada baris ke-" + (i + 1) + ": " + String.join(", ", penonton[i]));
        }
    }
}
```

#### 2.1.2 Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Output Percobaan 1](images/bioskop.png)

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apakah pengisian elemen array harus dilakukan secara berurutan mulai dari indeks ke-0? Jelaskan!
  * **Jawab:** Tidak harus. Elemen bisa diisi acak karena diakses langsung lewat indeks baris dan kolom.
* **Pertanyaan 2:** Mengapa terdapat null pada daftar nama penonton? Jelaskan dari sisi nilai default array.
  * **Jawab:** Nilai default array `String` (tipe referensi) adalah `null`, jadi elemen yang belum diisi tercetak `null`.
* **Pertanyaan 3:** Lengkapi pengisian pada langkah 3 jika ada elemen yang belum terisi, lalu jalankan kembali program.
  * **Jawab:** Elemen yang belum terisi dilengkapi (`penonton[3][1] = "Hana";`), sehingga tidak ada lagi `null`.
* **Pertanyaan 4:** Jelaskan fungsi dari `penonton.length` dan `penonton[0].length`!
  * **Jawab:** `penonton.length` adalah jumlah baris (4). `penonton[0].length` adalah jumlah kolom pada baris ke-0 (2). Output: 4, 2, 2, 2, 2.
* **Pertanyaan 5:** Apakah `penonton[0].length` sampai `penonton[3].length` memiliki nilai yang sama? Mengapa?
  * **Jawab:** Sama (2), karena dibuat dengan `new String[4][2]`.
* **Pertanyaan 6:** Modifikasi untuk menampilkan panjang setiap baris menggunakan `for` loop.
  * **Jawab:** Output `4`, lalu `Panjang baris ke-1: 2` sampai `Panjang baris ke-4: 2`.
* **Pertanyaan 7:** Modifikasi untuk menampilkan panjang setiap baris menggunakan `foreach` loop.
  * **Jawab:** Output `4`, lalu `Panjang baris: 2` sebanyak 4 kali.
* **Pertanyaan 8:** Tampilkan nama penonton pada baris ke-3 (indeks 2) menggunakan `for` loop.
  * **Jawab:** Output `Penonton pada baris ke-3:`, lalu `Eka` dan `Farhan`.
* **Pertanyaan 9:** Ubah Pertanyaan 8 menjadi `foreach` loop.
  * **Jawab:** Hasilnya sama dengan Pertanyaan 8, dengan kode lebih ringkas.
* **Pertanyaan 10:** Tampilkan nama penonton setiap baris menggunakan `String.join()`.
  * **Jawab:** Output `Penonton pada baris ke-1: Amin, Bena`, dan seterusnya sampai baris ke-4 (`Gisel, Hana`).
* **Pertanyaan 11:** Apa kekurangan dan kelebihan `foreach` loop dibandingkan `for` loop?
  * **Jawab:** Kelebihan: lebih ringkas dan aman dari salah indeks. Kekurangan: tidak punya akses indeks dan tidak bisa mengubah elemen primitif lewat variabel loop.
* **Pertanyaan 12:** Berapa indeks baris maksimal untuk array `penonton`? Dari mana nilai itu diperoleh?
  * **Jawab:** 3, dari `penonton.length - 1`.
* **Pertanyaan 13:** Berapa indeks kolom maksimal? Apakah nilainya sama untuk setiap baris?
  * **Jawab:** 1 (`penonton[i].length - 1`). Nilainya sama untuk setiap baris karena array ini persegi.
* **Pertanyaan 14:** Apa fungsi `String.join()`? Jelaskan parameter yang diterimanya.
  * **Jawab:** Menggabungkan beberapa string dengan pemisah. Parameter pertama adalah pemisah (*delimiter*), parameter berikutnya adalah array atau daftar string yang digabung.

**Pertanyaan Diskusi 1:** `penonton[1] = null;` lalu `penonton[1].length`, bandingkan dengan `penonton[1][0] = null;`.
* **Jawab:** `penonton[1] = null;` membuat barisnya tidak ada, sehingga `penonton[1].length` menghasilkan `NullPointerException`. `penonton[1][0] = null;` hanya mengosongkan satu elemen, baris tetap ada (length 2).

**Pertanyaan Diskusi 2:** Apakah `penonton.length` dapat berubah setelah array dibuat? Bagaimana jika ingin menambah baris?
* **Jawab:** Tidak, ukuran array tetap. Untuk menambah baris, buat array baru yang lebih besar lalu salin isinya, atau pakai `ArrayList`.

---

### 2.2 Percobaan 2: Scanner dan Perulangan untuk Input dan Output Array 2 Dimensi

#### 2.2.1 Kode Program Java
```java
package Week10;

import java.util.InputMismatchException;
import java.util.Scanner;

public class BioskopWithScanner22 {

    // Membaca bilangan bulat dengan aman (Pertanyaan Diskusi: InputMismatchException)
    static int bacaInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int nilai = sc.nextInt();
                sc.nextLine(); // buang newline yang tertinggal
                return nilai;
            } catch (InputMismatchException e) {
                sc.nextLine(); // buang input yang salah
                System.out.println("Input harus berupa angka!");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int baris, kolom, menu;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        // Pertanyaan 2: menu (1 Input, 2 Tampilkan, 3 Exit)
        do {
            System.out.println("\n===== MENU BIOSKOP =====");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan daftar penonton");
            System.out.println("3. Exit");
            menu = bacaInt(sc, "Pilih menu: ");

            switch (menu) {
                case 1:
                    while (true) {
                        System.out.print("Masukkan nama: ");
                        nama = sc.nextLine();

                        // Pertanyaan 3 & 4: validasi rentang dan cek kursi terisi
                        while (true) {
                            baris = bacaInt(sc, "Masukkan baris: ");
                            kolom = bacaInt(sc, "Masukkan kolom: ");

                            if (baris < 1 || baris > penonton.length
                                    || kolom < 1 || kolom > penonton[baris - 1].length) {
                                System.out.println("Kursi tidak tersedia! Baris 1-" + penonton.length
                                        + ", kolom 1-" + penonton[0].length + ".");
                            } else if (penonton[baris - 1][kolom - 1] != null) {
                                System.out.println("Kursi sudah terisi oleh "
                                        + penonton[baris - 1][kolom - 1] + ". Pilih kursi lain!");
                            } else {
                                break;
                            }
                        }

                        penonton[baris - 1][kolom - 1] = nama;

                        System.out.print("Input penonton lainnya? (y/n): ");
                        pilihan = sc.nextLine();

                        if (pilihan.equalsIgnoreCase("n")) {
                            break;
                        }
                    }
                    break;

                case 2:
                    // Pertanyaan 5: tampilkan *** untuk kursi kosong
                    System.out.println("\nDaftar penonton:");
                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            String isi = (penonton[i][j] == null) ? "***" : penonton[i][j];
                            System.out.print(isi + "\t");
                        }
                        System.out.println();
                    }
                    break;

                case 3:
                    System.out.println("Terima kasih!");
                    break;

                default:
                    System.out.println("Menu tidak valid!");
            }
        } while (menu != 3);

        sc.close();
    }
}
```

#### 2.2.2 Hasil Running / Screenshot Output
Contoh hasil running (kursi terisi pada posisi (1,2), (2,1), dan (3,1), kemudian daftar kursi ditampilkan):
```text
===== MENU BIOSKOP =====
1. Input data penonton
2. Tampilkan daftar penonton
3. Exit
Pilih menu: 1
Masukkan nama: Agus
Masukkan baris: 1
Masukkan kolom: 2
Input penonton lainnya? (y/n): y
Masukkan nama: Indah
Masukkan baris: 2
Masukkan kolom: 1
Input penonton lainnya? (y/n): y
Masukkan nama: Sonya
Masukkan baris: 3
Masukkan kolom: 1
Input penonton lainnya? (y/n): n

===== MENU BIOSKOP =====
1. Input data penonton
2. Tampilkan daftar penonton
3. Exit
Pilih menu: 2

Daftar penonton:
***     Agus
Indah   ***
Sonya   ***
***     ***

===== MENU BIOSKOP =====
1. Input data penonton
2. Tampilkan daftar penonton
3. Exit
Pilih menu: 3
Terima kasih!
```

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apakah pengisian elemen array dari Scanner harus berurutan mulai dari indeks ke-0? Jelaskan!
  * **Jawab:** Tidak harus. Posisi ditentukan oleh baris dan kolom yang diketik pengguna.
* **Pertanyaan 2:** Modifikasi program agar menampilkan menu (1 Input data penonton, 2 Tampilkan daftar penonton, 3 Exit).
  * **Jawab:** Menu dibuat dengan `do-while` dan `switch-case`, berulang sampai pengguna memilih 3 (Exit).
* **Pertanyaan 3:** Modifikasi program untuk menangani nomor baris atau kolom yang tidak tersedia.
  * **Jawab:** Ditambah validasi rentang dengan `penonton.length` dan `penonton[baris - 1].length`, lalu input diminta ulang.
* **Pertanyaan 4:** Pada menu 1, tampilkan peringatan jika kursi sudah terisi, lalu minta baris dan kolom kembali.
  * **Jawab:** Dicek dengan `penonton[baris - 1][kolom - 1] != null`. Jika sudah terisi, tampil peringatan lalu baris dan kolom diminta ulang.
* **Pertanyaan 5:** Pada menu 2, tampilkan `***` sebagai pengganti `null`.
  * **Jawab:** Memakai ternary `(penonton[i][j] == null) ? "***" : penonton[i][j]`.

**Pertanyaan Diskusi 1:** Bagaimana program seharusnya menangani `InputMismatchException` jika pengguna mengetik huruf?
* **Jawab:** Cek `sc.hasNextInt()` sebelum `nextInt()`, atau pakai `try-catch`, lalu minta input ulang.

**Pertanyaan Diskusi 2:** Jika ukuran kursi ditentukan pengguna, bagian mana yang diubah? Mengapa array 2 dimensi tidak bisa diubah ukurannya?
* **Jawab:** Ganti `new String[4][2]` menjadi `new String[baris][kolom]` setelah nilainya dibaca. Ukuran array tidak bisa berubah karena memori dialokasikan dengan ukuran pasti saat array dibuat.

---

### 2.3 Percobaan 3: Array 2 Dimensi dengan Panjang Baris Berbeda (Jagged Array)

#### 2.3.1 Kode Program Java
```java
package Week10;

import java.util.Arrays;

public class Numbers22 {
    public static void main(String[] args) {
        int[][] myNumbers = new int[3][];
        myNumbers[0] = new int[5];
        myNumbers[1] = new int[3];
        myNumbers[2] = new int[1];

        // Kode 16: tampilkan tiap baris
        System.out.println("--- Arrays.toString(myNumbers[i]) ---");
        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println(Arrays.toString(myNumbers[i]));
        }

        // Pertanyaan 2: Arrays.toString() pada array 2 dimensi (hanya satu level)
        System.out.println("\n--- Arrays.toString(myNumbers) ---");
        System.out.println(Arrays.toString(myNumbers));

        // Pertanyaan 3: deepToString()
        System.out.println("\n--- Arrays.deepToString(myNumbers) ---");
        System.out.println(Arrays.deepToString(myNumbers));

        // Pertanyaan 5: panjang tiap baris
        System.out.println("\n--- Panjang setiap baris ---");
        for (int i = 0; i < myNumbers.length; i++) {
            System.out.println("Panjang baris ke-" + (i + 1) + ": " + myNumbers[i].length);
        }

        // Pertanyaan 7: mengganti referensi baris ke-0
        System.out.println("\n--- myNumbers[0] = new int[7] ---");
        myNumbers[0] = new int[7];
        System.out.println(myNumbers.length);
        System.out.println(myNumbers[0].length);

        // Pertanyaan Diskusi 1: menyalin referensi (bukan nilai)
        System.out.println("\n--- Salin referensi ---");
        int[][] salinan = myNumbers;
        salinan[0][0] = 99;
        System.out.println(myNumbers[0][0]); // ikut berubah menjadi 99

        // Pertanyaan Diskusi 2: deep copy
        System.out.println("\n--- Deep copy ---");
        int[][] deepCopy = new int[myNumbers.length][];
        for (int i = 0; i < myNumbers.length; i++) {
            deepCopy[i] = Arrays.copyOf(myNumbers[i], myNumbers[i].length);
        }
        deepCopy[0][0] = 1;
        System.out.println("myNumbers[0][0] = " + myNumbers[0][0]); // tetap 99
        System.out.println("deepCopy[0][0]  = " + deepCopy[0][0]);  // 1

        // clone() hanya shallow copy: baris dalam tetap dipakai bersama
        int[][] hasilClone = myNumbers.clone();
        hasilClone[1][0] = 55;
        System.out.println("myNumbers[1][0] setelah clone diubah = " + myNumbers[1][0]); // 55
    }
}
```

#### 2.3.2 Hasil Running / Screenshot Output
Contoh hasil running:
```text
--- Arrays.toString(myNumbers[i]) ---
[0, 0, 0, 0, 0]
[0, 0, 0]
[0]

--- Arrays.toString(myNumbers) ---
[[I@... , [I@... , [I@...]

--- Arrays.deepToString(myNumbers) ---
[[0, 0, 0, 0, 0], [0, 0, 0], [0]]

--- Panjang setiap baris ---
Panjang baris ke-1: 5
Panjang baris ke-2: 3
Panjang baris ke-3: 1

--- myNumbers[0] = new int[7] ---
3
7

--- Salin referensi ---
99

--- Deep copy ---
myNumbers[0][0] = 99
deepCopy[0][0]  = 1
myNumbers[1][0] setelah clone diubah = 55
```
Catatan: bagian alamat objek pada `Arrays.toString(myNumbers)` berbeda-beda setiap program dijalankan.

#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apa fungsi dari `Arrays.toString()`?
  * **Jawab:** Mengubah isi array 1 dimensi menjadi teks `[a, b, c]` agar mudah dicetak.
* **Pertanyaan 2:** Apa yang tampil jika memanggil `Arrays.toString(myNumbers)`? Jelaskan.
  * **Jawab:** Tampil kode referensi seperti `[[I@1b6d3586, ...]`, karena elemennya adalah array (objek) dan `toString()` hanya bekerja satu level.
* **Pertanyaan 3:** Bandingkan `Arrays.deepToString(myNumbers)` dengan Kode 16. Mengapa `deepToString()` diperlukan?
  * **Jawab:** Tampil `[[0, 0, 0, 0, 0], [0, 0, 0], [0]]`. `deepToString()` diperlukan karena menelusuri array bersarang.
* **Pertanyaan 4:** Apa nilai default untuk elemen array bertipe `int`?
  * **Jawab:** 0.
* **Pertanyaan 5:** Tampilkan panjang setiap baris, lalu amati hasilnya.
  * **Jawab:** Output 5, 3, dan 1 (panjang tiap baris berbeda).
* **Pertanyaan 6:** Apakah panjang array dapat dimodifikasi setelah diinstansiasi? Jelaskan.
  * **Jawab:** Tidak, panjang array tetap sejak dibuat.
* **Pertanyaan 7:** Jalankan `myNumbers[0] = new int[7];`, lalu cetak `myNumbers.length` dan `myNumbers[0].length`. Bagian mana yang berubah? Mengapa?
  * **Jawab:** `myNumbers.length` tetap 3, `myNumbers[0].length` menjadi 7. Yang diganti hanya referensi baris ke-0 dengan array baru.

**Pertanyaan Diskusi 1:** Mengapa nilai `myNumbers` ikut berubah setelah `salinan[0][0] = 99;`? Apa bedanya dengan menyalin satu per satu?
* **Jawab:** `salinan = myNumbers` hanya menyalin referensi, jadi keduanya menunjuk array yang sama. Menyalin satu per satu membuat array baru yang independen.

**Pertanyaan Diskusi 2:** Bagaimana kode penyalinan array 2 dimensi yang benar? Apakah `clone()` sudah cukup?
* **Jawab:** Gunakan deep copy (salin tiap baris dengan `Arrays.copyOf`, lihat kode). `clone()` tidak cukup karena hanya shallow copy, baris dalam tetap dipakai bersama.

---

### 2.4 Percobaan 4: Studi Kasus SIAKAD

#### 2.4.1 Kode Program Java
```java
package Week10;

import java.util.Scanner;

public class SIAKAD22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Pertanyaan 1: jumlah mahasiswa dan mata kuliah ditentukan saat program berjalan
        System.out.print("Jumlah mahasiswa: ");
        int jumlahMahasiswa = sc.nextInt();
        System.out.print("Jumlah mata kuliah: ");
        int jumlahMataKuliah = sc.nextInt();

        int[][] nilai = new int[jumlahMahasiswa][jumlahMataKuliah];

        // Langkah 3 & 4: input nilai dan rata-rata per mahasiswa
        for (int i = 0; i < nilai.length; i++) {
            System.out.println("\nInput nilai mahasiswa ke-" + (i + 1));
            double totalPerSiswa = 0;

            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print("Nilai mata kuliah " + (j + 1) + ": ");
                nilai[i][j] = sc.nextInt();
                totalPerSiswa += nilai[i][j];
            }

            System.out.println("Nilai rata-rata: " + totalPerSiswa / nilai[i].length);
        }

        // Langkah 5: rata-rata per mata kuliah
        System.out.println("\n========================================");
        System.out.println("Rata-rata nilai setiap mata kuliah:");

        for (int j = 0; j < nilai[0].length; j++) {
            double totalPerMatkul = 0;

            for (int i = 0; i < nilai.length; i++) {
                totalPerMatkul += nilai[i][j];
            }

            System.out.println("Mata kuliah " + (j + 1) + ": " + totalPerMatkul / nilai.length);
        }

        sc.close();
    }
}
```

#### 2.4.2 Hasil Running / Screenshot Output
Contoh hasil running (4 mahasiswa dan 3 mata kuliah; data nilai: 80, 70, 90; 60, 75, 85; 90, 80, 70; 75, 85, 95):
```text
Jumlah mahasiswa: 4
Jumlah mata kuliah: 3

Input nilai mahasiswa ke-1
Nilai mata kuliah 1: 80
Nilai mata kuliah 2: 70
Nilai mata kuliah 3: 90
Nilai rata-rata: 80.0

Input nilai mahasiswa ke-2
Nilai mata kuliah 1: 60
Nilai mata kuliah 2: 75
Nilai mata kuliah 3: 85
Nilai rata-rata: 73.33333333333333

Input nilai mahasiswa ke-3
Nilai mata kuliah 1: 90
Nilai mata kuliah 2: 80
Nilai mata kuliah 3: 70
Nilai rata-rata: 80.0

Input nilai mahasiswa ke-4
Nilai mata kuliah 1: 75
Nilai mata kuliah 2: 85
Nilai mata kuliah 3: 95
Nilai rata-rata: 85.0

========================================
Rata-rata nilai setiap mata kuliah:
Mata kuliah 1: 76.25
Mata kuliah 2: 77.5
Mata kuliah 3: 85.0
```

#### 2.4.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Modifikasi program SIAKAD agar jumlah mahasiswa dan mata kuliah dapat ditentukan saat program berjalan.
  * **Jawab:** Jumlah mahasiswa dan mata kuliah dibaca dengan `Scanner`, array dibuat `new int[jumlahMahasiswa][jumlahMataKuliah]`, dan semua loop memakai `length`.

**Pertanyaan Diskusi 1:** Apa yang terjadi jika `totalPerSiswa` dideklarasikan di luar loop? Jelaskan dengan contoh nilai.
* **Jawab:** Total tidak di-reset sehingga menumpuk antar mahasiswa. Contoh: mahasiswa 1 total 240, mahasiswa 2 (60, 60, 60) menjadi total 420, rata-rata 140, padahal seharusnya 60.

**Pertanyaan Diskusi 2:** Bagaimana pengaruh nilai yang belum diisi (0) terhadap rata-rata? Perlukah dibedakan dari "nilainya 0"?
* **Jawab:** Rata-rata menjadi lebih rendah dari seharusnya. Sebaiknya dibedakan, misalnya dengan penanda `-1` yang dilewati saat menghitung.

---

## 3: TUGAS MANDIRI

Berikut adalah daftar tugas yang dikerjakan pada Jobsheet ini:

- [x] **Tugas 1:** Menyimpan hasil survei 10 responden x 6 pertanyaan (jawaban 1-5) ke array 2 dimensi.
- [x] **Tugas 2:** Menampilkan nilai rata-rata untuk setiap responden dan setiap pertanyaan.
- [x] **Tugas 3:** Menampilkan nilai rata-rata keseluruhan.

### 3.1 Implementasi Kode Tugas

```java
import java.util.Scanner;

public class Survei22 {
    public static void main(String[] args) {
        final int JUMLAH_RESPONDEN = 10;
        final int JUMLAH_PERTANYAAN = 6;

        Scanner sc = new Scanner(System.in);
        int[][] survei = new int[JUMLAH_RESPONDEN][JUMLAH_PERTANYAAN];

        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                int jawaban;
                do {
                    System.out.print("Jawaban pertanyaan " + (j + 1) + " (1-5): ");
                    jawaban = sc.nextInt();
                    if (jawaban < 1 || jawaban > 5) {
                        System.out.println("Jawaban harus 1 sampai 5!");
                    }
                } while (jawaban < 1 || jawaban > 5);
                survei[i][j] = jawaban;
            }
        }

        double totalKeseluruhan = 0;

        System.out.println("\n=== Rata-rata Setiap Responden ===");
        for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
            double totalResponden = 0;
            for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
                totalResponden += survei[i][j];
            }
            totalKeseluruhan += totalResponden;
            System.out.printf("Responden %d: %.2f\n", (i + 1), totalResponden / JUMLAH_PERTANYAAN);
        }

        System.out.println("\n=== Rata-rata Setiap Pertanyaan ===");
        for (int j = 0; j < JUMLAH_PERTANYAAN; j++) {
            double totalPertanyaan = 0;
            for (int i = 0; i < JUMLAH_RESPONDEN; i++) {
                totalPertanyaan += survei[i][j];
            }
            System.out.printf("Pertanyaan %d: %.2f\n", (j + 1), totalPertanyaan / JUMLAH_RESPONDEN);
        }

        System.out.println("\n=== Rata-rata Keseluruhan ===");
        System.out.printf("Rata-rata seluruh jawaban: %.2f\n",
                totalKeseluruhan / (JUMLAH_RESPONDEN * JUMLAH_PERTANYAAN));
    }
}
```

Contoh hasil running menggunakan pola jawaban yang bervariasi (setiap responden mengisi 6 jawaban dengan rentang 1–5):
```text
=== Rata-rata Setiap Responden ===
Responden 1: 2.67
Responden 2: 3.00
Responden 3: 3.33
Responden 4: 2.83
Responden 5: 3.17
Responden 6: 3.00
Responden 7: 2.50
Responden 8: 3.50
Responden 9: 3.17
Responden 10: 2.83

=== Rata-rata Setiap Pertanyaan ===
Pertanyaan 1: 2.90
Pertanyaan 2: 3.10
Pertanyaan 3: 3.00
Pertanyaan 4: 3.20
Pertanyaan 5: 3.10
Pertanyaan 6: 2.70

=== Rata-rata Keseluruhan ===
Rata-rata seluruh jawaban: 3.00
```
Catatan: angka di atas merupakan contoh hasil; hasil aktual mengikuti jawaban yang dimasukkan saat program dijalankan.

---

## 4: REFLEKSI

1. **Sebutkan dua situasi nyata yang cocok dimodelkan dengan array 2 dimensi, dan jelaskan baris serta kolomnya.**
   * **Jawab:** Tabel nilai (baris = mahasiswa, kolom = mata kuliah) dan denah kursi bioskop (baris = baris kursi, kolom = nomor kursi).
2. **Apa perbedaan utama array 2 dimensi persegi dan jagged array? Berikan satu contoh untuk masing-masing.**
   * **Jawab:** Array persegi punya jumlah kolom yang sama di tiap baris, contohnya tabel nilai. Jagged array jumlah kolomnya boleh berbeda, contohnya daftar mata kuliah tiap semester.
3. **Di bagian mana Anda paling sering melakukan kesalahan indeks? Bagaimana mencegahnya?**
   * **Jawab:** Saat mengubah input baris dan kolom (mulai dari 1) ke indeks (mulai dari 0), yaitu `baris - 1` dan `kolom - 1`. Cegah dengan validasi input dan selalu memakai `length` sebagai batas loop.

---

## 5: KESIMPULAN

Array 2 dimensi adalah array yang elemennya berupa array, diakses dengan `array[i][j]` dan diproses dengan nested loop berbatas `length`. Jagged array memungkinkan panjang baris berbeda, dan penyalinannya harus deep copy karena penugasan biasa hanya menyalin referensi. Perhitungan rata-rata per baris dan per kolom harus memperhatikan inisialisasi total pada loop yang tepat dan pembagi dari `length`.