# JOBSHEET 14 - FUNGSI REKURSIF

**Identitas Mahasiswa:**
- **Nama:** Muhammad Izzuddin Nur N.
- **NIM:** 264107020245
- **Kelas / No. Presensi:** 1I / 22

---

## 1: TUJUAN PRAKTIKUM

1. Mahasiswa memahami konsep fungsi rekursif.
2. Mahasiswa mampu mengimplementasikan fungsi rekursif dalam kode program Java.

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Fungsi Faktorial secara Rekursif dan Iteratif

Program menghitung nilai faktorial suatu bilangan menggunakan fungsi rekursif (`faktorialRekursif()`) yang memanggil dirinya sendiri hingga mencapai *base case*, dan membandingkannya dengan fungsi iteratif (`faktorialIteratif()`) menggunakan perulangan `for`.

#### 2.1.1 Kode Program Java
```java
// Percobaan1.java
package Week13;

public class Percobaan1 {

    static int faktorialRekursif(int n) {
        if (n == 0) {
            return (1);
        } else {
            return (n * faktorialRekursif(n - 1));
        }
    }

    static int faktorialIteratif(int n) {
        int faktor = 1;
        for (int i = n; i >= 1; i--) {
            faktor = faktor * i;
        }
        return faktor;
    }

    public static void main(String[] args) {
        System.out.println(faktorialRekursif(5));
        System.out.println(faktorialIteratif(5));
    }
}
```

#### 2.1.2 Hasil Running / Screenshot Output

![Output Percobaan 1](images/percobaan1.png)

```text
120
120
```

#### 2.1.3 Jawaban Pertanyaan
- **Pertanyaan 1:** Apa yang dimaksud dengan fungsi rekursif? Tunjukkan bagian *Base Case* dan *Recursion Call* pada fungsi `faktorialRekursif()` serta jelaskan kegunaan masing-masing.
  - **Jawab:** Fungsi rekursif adalah fungsi yang memanggil dirinya sendiri untuk menyelesaikan sub-masalah yang lebih kecil.
    - **Base Case:** `if (n == 0) { return (1); }` — kondisi berhenti agar fungsi tidak memanggil dirinya terus-menerus tanpa akhir.
    - **Recursion Call:** `return (n * faktorialRekursif(n - 1));` — pemanggilan ulang fungsi dengan nilai parameter yang diperkecil menuju *base case*.
- **Pertanyaan 2:** Jalankan program dengan nilai `n = 0, 1, dan 5`. Bandingkan hasil dari fungsi `faktorialRekursif()` dan `faktorialIteratif()`. Jelaskan perbedaan alur eksekusi kedua fungsi tersebut.
  - **Jawab:** Keduanya menghasilkan nilai yang sama (`n=0` menghasilkan `1`, `n=1` menghasilkan `1`, `n=5` menghasilkan `120`).
    - **Rekursif:** Menumpuk pemanggilan fungsi di *call stack* (fase ekspansi dari `n` turun ke `0`), lalu menghitung perkalian saat kembali (fase substitusi).
    - **Iteratif:** Mengalikan variabel akumulator `faktor` secara langsung dalam satu *stack frame* menggunakan perulangan `for`.
- **Pertanyaan 3:** Tanpa menjalankan program, jabarkan trace fase ekspansi dan fase substitusi dari pemanggilan `faktorialRekursif(4)`. Kemudian jalankan program untuk memeriksa hasilnya.
  - **Jawab:**
    - **Fase Ekspansi:**
      `faktorialRekursif(4)` → `4 * faktorialRekursif(3)` → `3 * faktorialRekursif(2)` → `2 * faktorialRekursif(1)` → `1 * faktorialRekursif(0)` → mencapai *base case* (`return 1`).
    - **Fase Substitusi:**
      `1 * 1 = 1` → `2 * 1 = 2` → `3 * 2 = 6` → `4 * 6 = 24`. Hasil akhir: `24`.
- **Pertanyaan 4:** Ubah *Recursion Call* dari `faktorialRekursif(n-1)` menjadi `faktorialRekursif(n+1)`, lalu jalankan program dengan `n = 5`. Jelaskan mengapa terjadi `StackOverflowError` dan perbaiki kode program tersebut.
  - **Jawab:** Terjadi `StackOverflowError` karena nilai `n` terus bertambah (`5, 6, 7, ...`) dan menjauhi *base case* (`n == 0`). Pemanggilan fungsi tidak pernah berhenti hingga memori *call stack* penuh. Perbaikannya adalah mengembalikan argumen menjadi `faktorialRekursif(n - 1)`.

---

### 2.2 Percobaan 2: Fungsi Perpangkatan secara Rekursif

Program menghitung nilai perpangkatan $x^y$ menggunakan fungsi rekursif `hitungPangkat()`, mencetak deret perkaliannya, serta membandingkannya dengan fungsi iteratif `hitungPangkatIteratif()`.

#### 2.2.1 Kode Program Java
```java
// Percobaan2.java
package Week13;

import java.util.Scanner;

public class Percobaan2 {

    static int hitungPangkat(int x, int y) {
        if (y == 0) {
            System.out.print("1");
            return (1);
        } else {
            System.out.print(x + "x");
            return (x * hitungPangkat(x, y - 1));
        }
    }

    static int hitungPangkatIteratif(int x, int y) {
        int hasil = 1;
        for (int i = 1; i <= y; i++) {
            hasil *= x;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bilangan, pangkat;

        System.out.print("Bilangan yang dihitung: ");
        bilangan = sc.nextInt();
        System.out.print("Pangkat: ");
        pangkat = sc.nextInt();

        System.out.print("Hasil rekursif: ");
        int hasilRekursif = hitungPangkat(bilangan, pangkat);
        System.out.println(" = " + hasilRekursif);

        System.out.println("Hasil iteratif: " + hitungPangkatIteratif(bilangan, pangkat));

        sc.close();
    }
}
```

#### 2.2.2 Hasil Running / Screenshot Output

![Output Percobaan 2](images/percobaan2.png)

```text
Bilangan yang dihitung: 2
Pangkat: 5
Hasil rekursif: 2x2x2x2x2x1 = 32
Hasil iteratif: 32
```

#### 2.2.3 Jawaban Pertanyaan
- **Pertanyaan 1:** Pada `Percobaan2`, jelaskan kapan pemanggilan fungsi rekursif `hitungPangkat()` berhenti. Tunjukkan bagian *Base Case* dan *Recursion Call* pada fungsi tersebut.
  - **Jawab:** Pemanggilan fungsi berhenti ketika nilai pangkat `y` mencapai `0`.
    - **Base Case:** `if (y == 0) { return (1); }`
    - **Recursion Call:** `return (x * hitungPangkat(x, y - 1));`
- **Pertanyaan 2:** Prediksi hasil pemanggilan `hitungPangkat(5,0)` dan `hitungPangkat(0,5)`, kemudian jalankan program untuk memeriksa jawaban Anda. Jelaskan hasilnya.
  - **Jawab:**
    - `hitungPangkat(5, 0)` menghasilkan `1` karena langsung memenuhi *base case* `y == 0` (bilangan apa pun dipangkatkan 0 bernilai 1).
    - `hitungPangkat(0, 5)` menghasilkan `0` karena melakukan perkalian `0 * 0 * 0 * 0 * 0 * 1 = 0`.
- **Pertanyaan 3:** Tambahkan kode program untuk mencetak deret perhitungan pangkatnya. Contoh: `hitungPangkat(2,5)` dicetak `2x2x2x2x2x1 = 32`.
  - **Jawab:** Tambahkan `System.out.print(x + "x");` pada blok `else` sebelum pemanggilan rekursif dan `System.out.print("1");` pada blok *base case* `y == 0`. (Lihat Kode 2.2.1 dan Output 2.2.2)
- **Pertanyaan 4:** Buatlah fungsi `hitungPangkatIteratif()` sebagai pembanding. Uji kedua fungsi menggunakan input yang sama dan bandingkan hasilnya.
  - **Jawab:** Fungsi `hitungPangkatIteratif()` menggunakan perulangan `for` dari `1` sampai `y` untuk mengalikan `x`. Dengan input `bilangan = 2` dan `pangkat = 5`, kedua fungsi memberikan hasil akhir yang sama yaitu `32`.

---

### 2.3 Percobaan 3: Perhitungan Saldo Investasi secara Rekursif

Program menghitung akumulasi saldo investasi setelah beberapa tahun dengan bunga majemuk menggunakan fungsi rekursif `hitungLaba()`, termasuk modifikasi agar persentase laba dapat diinput secara dinamis.

#### 2.3.1 Kode Program Java
```java
// Percobaan3.java
package Week13;

import java.util.Scanner;

public class Percobaan3 {

    static double hitungLaba(double saldo, int tahun) {
        if (tahun == 0) {
            return (saldo);
        } else {
            return (1.11 * hitungLaba(saldo, tahun - 1));
        }
    }

    // Pertanyaan 4: modifikasi parameter persentase laba
    static double hitungLabaDinamis(double saldo, int tahun, double persenLaba) {
        if (tahun == 0) {
            return (saldo);
        } else {
            double faktorLaba = 1 + (persenLaba / 100.0);
            return (faktorLaba * hitungLabaDinamis(saldo, tahun - 1, persenLaba));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldoAwal;
        int tahun;

        System.out.print("Jumlah saldo awal : ");
        saldoAwal = sc.nextDouble();
        System.out.print("Lamanya investasi (tahun) : ");
        tahun = sc.nextInt();

        System.out.print("Jumlah saldo setelah " + tahun + " tahun (laba 11%): ");
        System.out.println(hitungLaba(saldoAwal, tahun));

        // Pengujian Pertanyaan 4: laba 5% dan 10%
        System.out.println("Saldo setelah " + tahun + " tahun (laba 5%) : " + hitungLabaDinamis(saldoAwal, tahun, 5));
        System.out.println("Saldo setelah " + tahun + " tahun (laba 10%): " + hitungLabaDinamis(saldoAwal, tahun, 10));

        sc.close();
    }
}
```

#### 2.3.2 Hasil Running / Screenshot Output

![Output Percobaan 3](images/percobaan3.png)

```text
Jumlah saldo awal : 100000
Lamanya investasi (tahun) : 3
Jumlah saldo setelah 3 tahun (laba 11%): 136763.1
Saldo setelah 3 tahun (laba 5%) : 115762.50000000001
Saldo setelah 3 tahun (laba 10%): 133100.00000000003
```

#### 2.3.3 Jawaban Pertanyaan
- **Pertanyaan 1:** Pada `Percobaan3`, tunjukkan bagian *Base Case* dan *Recursion Call* pada fungsi `hitungLaba()` serta jelaskan kegunaan masing-masing.
  - **Jawab:**
    - **Base Case:** `if (tahun == 0) { return (saldo); }` — mengembalikan nilai saldo awal ketika durasi investasi habis (0 tahun).
    - **Recursion Call:** `return (1.11 * hitungLaba(saldo, tahun - 1));` — mengalikan saldo tahun sebelumnya dengan `1.11` (saldo + laba 11%) sambil mengurangi sisa tahun sebesar 1.
- **Pertanyaan 2:** Jabarkan trace fase ekspansi dan fase substitusi dari pemanggilan `hitungLaba(100000,3)`, kemudian jalankan program untuk memeriksa hasilnya.
  - **Jawab:**
    - **Fase Ekspansi:**
      `hitungLaba(100000, 3)` → `1.11 * hitungLaba(100000, 2)` → `1.11 * hitungLaba(100000, 1)` → `1.11 * hitungLaba(100000, 0)` → *base case* (`return 100000`).
    - **Fase Substitusi:**
      Tahun 1: `1.11 * 100000 = 111000.0` → Tahun 2: `1.11 * 111000.0 = 123210.0` → Tahun 3: `1.11 * 123210.0 = 136763.1`.
- **Pertanyaan 3:** Prediksi hasil pemanggilan `hitungLaba(100000,0)` dan `hitungLaba(100000,1)`, kemudian buktikan dengan menjalankan program.
  - **Jawab:**
    - `hitungLaba(100000, 0)` menghasilkan `100000.0` (langsung masuk *base case*, belum ada laba).
    - `hitungLaba(100000, 1)` menghasilkan `111000.0` (`1.11 * 100000.0`).
- **Pertanyaan 4:** Modifikasi fungsi `hitungLaba()` agar persentase laba menjadi parameter tambahan. Uji program dengan saldo awal Rp100.000, persentase laba 5% dan 10%, serta lama investasi 3 tahun. Bandingkan hasilnya.
  - **Jawab:** Dengan saldo awal `100000` selama `3` tahun, laba `5%` menghasilkan `115762.5` ($100000 	imes 1.05^3$), sedangkan laba `10%` menghasilkan `133100.0` ($100000 	imes 1.10^3$). Selisih keuntungannya sebesar Rp17.337,5.

---

## 3: TUGAS MANDIRI

- [x] **Tugas 1:** Penjumlahan $N$ bilangan genap pertama menggunakan fungsi rekursif dan iteratif (`Tugas1DeretGenap22.java`).
- [x] **Tugas 2:** Perhitungan diskon bertingkat 10% per tahap menggunakan fungsi rekursif (`Tugas2DiskonBertingkat22.java`).

### 3.1 Implementasi Kode Tugas

**Tugas 1 - Penjumlahan N Bilangan Genap Pertama (Presensi 22 / Genap)**

Karena nomor presensi adalah **22 (Genap)**, program menghitung penjumlahan $N$ bilangan genap pertama ($2 + 4 + 6 + \dots + 2N$) menggunakan pendekatan rekursif dan iteratif sekaligus menampilkan deret penjumlahannya.

```java
// Tugas1DeretGenap22.java
package Week13;

import java.util.Scanner;

public class Tugas1DeretGenap22 {

    static int jumlahGenapRekursif(int n) {
        if (n == 1) {
            System.out.print("2");
            return 2;
        } else {
            int hasilSebelumnya = jumlahGenapRekursif(n - 1);
            int sukuKeN = 2 * n;
            System.out.print(" + " + sukuKeN);
            return hasilSebelumnya + sukuKeN;
        }
    }

    static int jumlahGenapIteratif(int n) {
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int sukuKeI = 2 * i;
            System.out.print(sukuKeI);
            if (i < n) {
                System.out.print(" + ");
            }
            total += sukuKeI;
        }
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        System.out.println("Rekursif:");
        int totalRekursif = jumlahGenapRekursif(n);
        System.out.println(" = " + totalRekursif);

        System.out.println("Iteratif:");
        int totalIteratif = jumlahGenapIteratif(n);
        System.out.println(" = " + totalIteratif);

        sc.close();
    }
}
```

Hasil running Tugas 1

![Output Tugas 1](images/tugas1.png)

```text
Masukkan N: 5
Rekursif:
2 + 4 + 6 + 8 + 10 = 30
Iteratif:
2 + 4 + 6 + 8 + 10 = 30
```

---

**Tugas 2 - Diskon Bertingkat 10% per Tahap**

Program menerima input harga awal barang dan jumlah tahapan diskon, lalu menghitung potongan 10% (mengalikan harga dengan `0.90`) secara rekursif pada setiap tahap hingga mencapai jumlah tahap yang diminta.

```java
// Tugas2DiskonBertingkat22.java
package Week13;

import java.util.Scanner;

public class Tugas2DiskonBertingkat22 {

    static double hitungDiskonBertingkat(double harga, int tahapSaatIni, int totalTahap) {
        if (tahapSaatIni > totalTahap) {
            return harga;
        }
        double hargaSetelahDiskon = harga * 0.90;
        System.out.printf("Harga setelah diskon tahap %d: Rp%.2f%n", tahapSaatIni, hargaSetelahDiskon);
        return hitungDiskonBertingkat(hargaSetelahDiskon, tahapSaatIni + 1, totalTahap);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan harga awal: ");
        double hargaAwal = sc.nextDouble();
        System.out.print("Masukkan jumlah tahapan diskon: ");
        int jumlahTahap = sc.nextInt();

        double hargaAkhir = hitungDiskonBertingkat(hargaAwal, 1, jumlahTahap);
        System.out.printf("Harga akhir: Rp%.2f%n", hargaAkhir);

        sc.close();
    }
}
```

Hasil running Tugas 2

![Output Tugas 2](images/tugas2.png)

```text
Masukkan harga awal: 100000
Masukkan jumlah tahapan diskon: 3
Harga setelah diskon tahap 1: Rp90000,00
Harga setelah diskon tahap 2: Rp81000,00
Harga setelah diskon tahap 3: Rp72900,00
Harga akhir: Rp72900,00
```

---

## 4: KESIMPULAN

Fungsi rekursif menyelesaikan permasalahan dengan memecahnya menjadi sub-masalah serupa yang lebih kecil melalui pemanggilan fungsi ke dirinya sendiri (*recursion call*) hingga mencapai kondisi berhenti (*base case*). Tanpa *base case* yang tepat, fungsi rekursif akan mengalami pemanggilan tanpa batas hingga memicu `StackOverflowError`. Dibandingkan pendekatan iteratif, rekursi membuat alur solusi matematis dan bertahap (seperti faktorial, perpangkatan, bunga majemuk, dan diskon beruntun) lebih ringkas, meski menggunakan memori *call stack* lebih besar.
