# JOBSHEET 9 - Array 1 Dimensi

**Identitas Mahasiswa:**
* **Nama:** Muhammad Izzuddin Nur N.
* **NIM:** 264107020245
* **Kelas / No. Presensi:** 1I / 22

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Memahami konsep array 1 dimensi serta cara mendeklarasikan, menginisialisasi, dan mengakses elemennya dalam bahasa Java.
2. Membuat program yang memanfaatkan array 1 dimensi untuk menyimpan dan mengolah data, termasuk menggunakan perulangan `for` dan `foreach`.
3. Menerapkan operasi aritmatika pada elemen array, seperti menghitung total, rata-rata, nilai tertinggi, dan nilai terendah.
4. Menerapkan algoritma pencarian (*searching*) dan pengurutan (*sorting*) sederhana pada array 1 dimensi.
5. Menerapkan array 1 dimensi untuk menyelesaikan studi kasus yang relevan dengan kehidupan kampus dan sehari-hari.

---

## 2: PRAKTIKUM

### 2.1 Percobaan 1: Deklarasi, Inisialisasi, Mengisi, dan Menampilkan Elemen Array

Pada percobaan ini dibuat array `bil` bertipe `int` berkapasitas 4 elemen, diisi dengan angka 5, 13, -7, 17, lalu ditampilkan dengan `for`, `foreach`, dan `Arrays.toString()`.

#### 2.1.1 Kode Program Java (`ArrayBilangan22.java`)
```java
package Week9;
import java.util.Arrays;
public class ArrayBilangan22 {
    public static void main(String[] args) {
        int [] bil = new int[4];
        bil[0] = 5;
        bil[1] = 13;
        bil[2] = -7;
        bil[3] = 17;

        for (int i = 0; i < bil.length; i++) {
            System.out.println("bil[" + i + "] = " + bil[i]);
        }

        for (int nilai : bil) {
            System.out.println(nilai);
        }

        System.out.println(Arrays.toString(bil));
}
}
```

#### 2.1.2 Hasil Running / Output
```text
$ java Week9.ArrayBilangan22
bil[0] = 5
bil[1] = 13
bil[2] = -7
bil[3] = 17
5
13
-7
17
[5, 13, -7, 17]
```

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Jika isi masing-masing elemen array `bil` diubah dengan angka 5.0, 12867, 7.5, 2000000, apa yang terjadi? Mengapa bisa demikian?
  * **Jawab:** Terjadi *compile error*. Array `bil` bertipe `int`, sedangkan 5.0 dan 7.5 bertipe `double` sehingga tidak bisa disimpan tanpa casting (*possible lossy conversion from double to int*). Angka 12867 dan 2000000 tidak bermasalah karena masih berupa bilangan bulat dalam rentang `int`.
```java
public class Q1 {
    public static void main(String[] args) {
        int[] bil = new int[4];
        bil[0] = 5.0;
        bil[1] = 12867;
        bil[2] = 7.5;
        bil[3] = 2000000;
    }
}
```

```text
Q1.java:4: error: incompatible types: possible lossy conversion from double to int
        bil[0] = 5.0;
                 ^
Q1.java:6: error: incompatible types: possible lossy conversion from double to int
        bil[2] = 7.5;
                 ^
2 errors
```

* **Pertanyaan 2:** Modifikasi kode program dengan inisialisasi elemen array sekaligus saat deklarasi.
  * **Jawab:** Cukup ditulis `int[] bil = {5, 13, -7, 17};` tanpa `new int[4]` dan tanpa pengisian satu per satu. Ukuran array otomatis mengikuti jumlah nilai (4).
  ```java
  int[] bil = {5, 13, -7, 17};
  ```
* **Pertanyaan 3:** Ubah statement penampilan menjadi `System.out.println("bil[" + i + "] = " + bil[i] + ", double = " + (bil[i] * 2));`. Apa keluarannya? Jelaskan maksudnya.
  * **Jawab:** Selain nilai elemen, program juga menampilkan hasil kali dua dari elemen tersebut (`bil[i] * 2`). Ekspresi dalam kurung dihitung lebih dulu, baru hasilnya digabung ke teks.
```text
bil[0] = 5, double = 10
bil[1] = 13, double = 26
bil[2] = -7, double = -14
bil[3] = 17, double = 34
```

* **Pertanyaan 4:** Jika kondisi for-loop diubah menjadi `i <= 4`, apa keluarannya? Mengapa demikian?
  * **Jawab:** Elemen indeks 0 sampai 3 tampil normal, lalu program berhenti dengan `ArrayIndexOutOfBoundsException` pada `i = 4`. Array berkapasitas 4 hanya memiliki indeks valid 0 sampai 3 (`length - 1`), sehingga `bil[4]` berada di luar rentang. Error ini muncul saat program berjalan (*runtime error*), bukan saat compile.
```text
bil[0] = 5
bil[1] = 13
bil[2] = -7
bil[3] = 17
Exception in thread "main" java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
	at Q4.main(Q4.java:5)
```

* **Pertanyaan 5:** Apa perbedaan menampilkan array menggunakan for loop, foreach loop, dan `Arrays.toString()`? Kapan sebaiknya masing-masing digunakan?
  * **Jawab:**

| Cara | Ciri | Digunakan saat |
|------|------|----------------|
| `for` | Memakai indeks `i`, paling fleksibel, bisa mengubah isi elemen dan membandingkan elemen yang bersebelahan | Perlu indeks, mengisi/mengubah elemen, atau menelusuri sebagian array |
| `foreach` | Lebih ringkas, tidak ada indeks, tidak bisa mengubah isi array | Hanya membaca/menampilkan semua elemen |
| `Arrays.toString()` | Satu baris, format `[a, b, c]`, tanpa perulangan manual | Menampilkan seluruh isi array dengan cepat, misalnya untuk debugging |

---

### 2.2 Percobaan 2: Studi Kasus SIAKAD - Input Nilai Mahasiswa dan Status Kelulusan

Dosen menginput nilai akhir 10 mahasiswa, lalu program menampilkan status kelulusan (LULUS jika nilai lebih dari 70).

#### 2.2.1 Kode Program Java (`ArrayNilai22.java`)
```java
package Week9;
import java.util.Scanner;
import java.util.Arrays;

public class ArrayNilai22 {
    public static void main(String[] args) {
        int [] nilaiAkhir = new int[10];
        Scanner input = new Scanner(System.in);

        for (int i = 0; i < nilaiAkhir.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiAkhir[i] = input.nextInt();
        }

        for (int i = 0; i < nilaiAkhir.length; i++) {
            String status = (nilaiAkhir[i] > 70) ? "LULUS" : "TIDAK LULUS";
            System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilaiAkhir[i] + " (" + status + ")");
        }
        
        System.out.println(Arrays.toString(nilaiAkhir));
        input.close();
    }
    
}
```

#### 2.2.2 Hasil Running / Output
Data uji: 85, 60, 72, 90, 45, 78, 66, 95, 50, 71.

```text
$ java Week9.ArrayNilai22
Masukkan nilai mahasiswa ke-1: 85
Masukkan nilai mahasiswa ke-2: 60
Masukkan nilai mahasiswa ke-3: 72
Masukkan nilai mahasiswa ke-4: 90
Masukkan nilai mahasiswa ke-5: 45
Masukkan nilai mahasiswa ke-6: 78
Masukkan nilai mahasiswa ke-7: 66
Masukkan nilai mahasiswa ke-8: 95
Masukkan nilai mahasiswa ke-9: 50
Masukkan nilai mahasiswa ke-10: 71
Mahasiswa ke-1: 85 (LULUS)
Mahasiswa ke-2: 60 (TIDAK LULUS)
Mahasiswa ke-3: 72 (LULUS)
Mahasiswa ke-4: 90 (LULUS)
Mahasiswa ke-5: 45 (TIDAK LULUS)
Mahasiswa ke-6: 78 (LULUS)
Mahasiswa ke-7: 66 (TIDAK LULUS)
Mahasiswa ke-8: 95 (LULUS)
Mahasiswa ke-9: 50 (TIDAK LULUS)
Mahasiswa ke-10: 71 (LULUS)
[85, 60, 72, 90, 45, 78, 66, 95, 50, 71]
```

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Apa yang dimaksud dengan kondisi `i < nilaiAkhir.length` pada perulangan di atas?
  * **Jawab:** `nilaiAkhir.length` adalah jumlah elemen array (10). Selama `i` masih lebih kecil dari 10, perulangan berjalan, sehingga `i` bernilai 0 sampai 9, tepat sesuai indeks yang valid. Dengan memakai `length`, program tidak error walaupun ukuran array diubah.
* **Pertanyaan 2:** Modifikasi program agar hanya menampilkan nilai mahasiswa yang lulus (nilai > 70). Jelaskan alurnya!
  * **Jawab:** Setelah semua nilai diinput, array ditelusuri satu per satu. Setiap elemen dicek dengan `if (nilai > 70)`; hanya jika benar, nomor dan nilainya dicetak. Elemen yang tidak memenuhi syarat dilewati. Kode lengkap ada pada `ArrayNilaiModif22.java` di bawah.
* **Pertanyaan 3:** Ubah perulangan langkah 4 dan 5 menjadi foreach. Apakah seluruh bagian dapat diubah? Jelaskan.
  * **Jawab:**
    * **Langkah 5 (menampilkan) bisa** memakai foreach, karena hanya membaca nilai. Konsekuensinya nomor urut mahasiswa harus dihitung manual dengan variabel penghitung, sebab foreach tidak menyediakan indeks.
    * **Langkah 4 (input) tidak bisa**, karena variabel foreach hanyalah salinan nilai elemen. Mengisinya (`nilai = input.nextInt()`) tidak mengubah isi array. Pengisian array membutuhkan akses indeks `nilaiAkhir[i]`.
* **Pertanyaan 4:** Modifikasi program agar menghitung dan menampilkan jumlah mahasiswa yang lulus dan tidak lulus.
  * **Jawab:** Ditambahkan dua variabel penghitung (`lulus` dan `tidakLulus`) yang ditambah 1 sesuai hasil pengecekan, lalu ditampilkan di akhir program.

**Kode modifikasi Pertanyaan 2, 3, dan 4 (`ArrayNilaiModif22.java`):**
```java
package Week9;
import java.util.Scanner;

// Pertanyaan Percobaan 2 no. 2, 3, dan 4:
// - hanya menampilkan mahasiswa yang lulus (nilai > 70)
// - memakai foreach loop untuk bagian yang bisa diubah
// - menghitung jumlah lulus dan tidak lulus
public class ArrayNilaiModif22 {
    public static void main(String[] args) {
        int[] nilaiAkhir = new int[10];
        Scanner input = new Scanner(System.in);

        // Pengisian array HARUS memakai for biasa karena butuh indeks i
        // (foreach hanya menyalin nilai elemen, tidak bisa mengisi array).
        for (int i = 0; i < nilaiAkhir.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiAkhir[i] = input.nextInt();
        }

        int lulus = 0;
        int tidakLulus = 0;

        System.out.println("\n=== Mahasiswa yang LULUS (nilai > 70) ===");
        // Penampilan bisa memakai foreach, tetapi nomor urut harus dihitung manual
        // karena foreach tidak menyediakan indeks.
        int nomor = 0;
        for (int nilai : nilaiAkhir) {
            nomor++;
            if (nilai > 70) {
                System.out.println("Mahasiswa ke-" + nomor + ": " + nilai + " (LULUS)");
                lulus++;
            } else {
                tidakLulus++;
            }
        }

        System.out.println("\nJumlah mahasiswa lulus       : " + lulus);
        System.out.println("Jumlah mahasiswa tidak lulus : " + tidakLulus);

        input.close();
    }
}
```

**Hasil running modifikasi:**
```text
$ java Week9.ArrayNilaiModif22
Masukkan nilai mahasiswa ke-1: 85
Masukkan nilai mahasiswa ke-2: 60
Masukkan nilai mahasiswa ke-3: 72
Masukkan nilai mahasiswa ke-4: 90
Masukkan nilai mahasiswa ke-5: 45
Masukkan nilai mahasiswa ke-6: 78
Masukkan nilai mahasiswa ke-7: 66
Masukkan nilai mahasiswa ke-8: 95
Masukkan nilai mahasiswa ke-9: 50
Masukkan nilai mahasiswa ke-10: 71

=== Mahasiswa yang LULUS (nilai > 70) ===
Mahasiswa ke-1: 85 (LULUS)
Mahasiswa ke-3: 72 (LULUS)
Mahasiswa ke-4: 90 (LULUS)
Mahasiswa ke-6: 78 (LULUS)
Mahasiswa ke-8: 95 (LULUS)
Mahasiswa ke-10: 71 (LULUS)

Jumlah mahasiswa lulus       : 6
Jumlah mahasiswa tidak lulus : 4
```

---

### 2.3 Percobaan 3: Operasi Aritmatika pada Array - Total, Rata-rata, Nilai Tertinggi dan Terendah

#### 2.3.1 Kode Program Java (`ArrayRataNilai22.java`)
```java
package Week9;
import java.util.Scanner;

public class ArrayRataNilai22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] nilaiMhs = new int[10];
        int total = 0;
        double rata2;

        for (int i = 0; i < nilaiMhs.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiMhs[i] = input.nextInt();
            total += nilaiMhs[i];
        }

        rata2 = (double) total / nilaiMhs.length;
        System.out.println("Total nilai: " + total);
        System.out.println("Rata-rata: " + rata2);

        int tertinggi = nilaiMhs[0];
        int terendah = nilaiMhs[0];
        for (int i = 1; i < nilaiMhs.length; i++) {
            if (nilaiMhs[i] > tertinggi) tertinggi = nilaiMhs[i];
            if (nilaiMhs[i] < terendah) terendah = nilaiMhs[i];
        }
        System.out.println("Nilai tertinggi: " + tertinggi);
        System.out.println("Nilai terendah: " + terendah);

        String predikat;
        if (rata2 >= 85) {
            predikat = "SANGAT BAIK";
        } else if (rata2 >= 70) {
            predikat = "BAIK";
        } else {
            predikat = "PERLU PENDAMPINGAN";
        }
        System.out.println("Predikat kelas: " + predikat);

        input.close();
    }
}
```

#### 2.3.2 Hasil Running / Output
```text
$ java Week9.ArrayRataNilai22
Masukkan nilai mahasiswa ke-1: 85
Masukkan nilai mahasiswa ke-2: 60
Masukkan nilai mahasiswa ke-3: 72
Masukkan nilai mahasiswa ke-4: 90
Masukkan nilai mahasiswa ke-5: 45
Masukkan nilai mahasiswa ke-6: 78
Masukkan nilai mahasiswa ke-7: 66
Masukkan nilai mahasiswa ke-8: 95
Masukkan nilai mahasiswa ke-9: 50
Masukkan nilai mahasiswa ke-10: 71
Total nilai: 712
Rata-rata: 71.2
Nilai tertinggi: 95
Nilai terendah: 45
Predikat kelas: BAIK
```

#### 2.3.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Modifikasi program agar menampilkan banyaknya mahasiswa yang lulus (nilai > 70).
  * **Jawab:** Ditambahkan variabel `jumlahLulus` yang dinaikkan setiap kali `nilaiMhs[i] > 70` pada saat input.
* **Pertanyaan 2:** Modifikasi program agar jumlah elemen berdasarkan input pengguna, tetapi total, rata-rata, tertinggi, dan terendah tetap benar.
  * **Jawab:** Jumlah mahasiswa `n` dibaca lebih dulu, lalu array dibuat dengan `new int[n]`. Semua perulangan dan pembagi rata-rata memakai `nilaiMhs.length`, bukan angka tetap 10.
* **Pertanyaan 3:** Mengapa rata-rata memakai `(double) total / nilaiMhs.length`, bukan langsung `total / nilaiMhs.length`?
  * **Jawab:** Jika `total` dan `length` sama-sama `int`, Java melakukan pembagian bilangan bulat dan membuang bagian desimalnya (712 / 10 = 71, bukan 71.2). Dengan `(double) total`, pembagian dilakukan secara desimal sehingga hasilnya akurat. Casting harus dilakukan pada `total` sebelum dibagi; jika hasil pembagian yang di-cast (`(double) (total / length)`), hasilnya tetap 71.0 karena desimal sudah hilang.
```text
71
71.2
71.0
```

**Kode modifikasi Pertanyaan 1 dan 2 (`ArrayRataNilaiModif22.java`):**
```java
package Week9;
import java.util.Scanner;

// Pertanyaan Percobaan 3 no. 1 dan 2:
// - jumlah mahasiswa ditentukan dari input pengguna
// - menampilkan banyaknya mahasiswa yang lulus (nilai > 70)
public class ArrayRataNilaiModif22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int n = input.nextInt();
        if (n <= 0) {
            System.out.println("Jumlah mahasiswa harus lebih dari 0.");
            input.close();
            return;
        }

        int[] nilaiMhs = new int[n];
        int total = 0;
        int jumlahLulus = 0;

        for (int i = 0; i < nilaiMhs.length; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilaiMhs[i] = input.nextInt();
            total += nilaiMhs[i];
            if (nilaiMhs[i] > 70) {
                jumlahLulus++;
            }
        }

        double rata2 = (double) total / nilaiMhs.length;
        System.out.println("Total nilai: " + total);
        System.out.println("Rata-rata: " + rata2);

        int tertinggi = nilaiMhs[0];
        int terendah = nilaiMhs[0];
        for (int i = 1; i < nilaiMhs.length; i++) {
            if (nilaiMhs[i] > tertinggi) tertinggi = nilaiMhs[i];
            if (nilaiMhs[i] < terendah) terendah = nilaiMhs[i];
        }
        System.out.println("Nilai tertinggi: " + tertinggi);
        System.out.println("Nilai terendah: " + terendah);
        System.out.println("Jumlah mahasiswa lulus (> 70): " + jumlahLulus);

        String predikat;
        if (rata2 >= 85) {
            predikat = "SANGAT BAIK";
        } else if (rata2 >= 70) {
            predikat = "BAIK";
        } else {
            predikat = "PERLU PENDAMPINGAN";
        }
        System.out.println("Predikat kelas: " + predikat);

        input.close();
    }
}
```

**Hasil running modifikasi** (5 mahasiswa: 85, 60, 72, 90, 71):
```text
$ java Week9.ArrayRataNilaiModif22
Masukkan jumlah mahasiswa: 5
Masukkan nilai mahasiswa ke-1: 85
Masukkan nilai mahasiswa ke-2: 60
Masukkan nilai mahasiswa ke-3: 72
Masukkan nilai mahasiswa ke-4: 90
Masukkan nilai mahasiswa ke-5: 71
Total nilai: 378
Rata-rata: 75.6
Nilai tertinggi: 90
Nilai terendah: 60
Jumlah mahasiswa lulus (> 70): 4
Predikat kelas: BAIK
```

---

### 2.4 Percobaan 4: Pencarian (Searching) dan Pengurutan (Sorting) Sederhana

#### 2.4.1 Kode Program Java

**Bagian A - Linear Search (`SearchNilai22.java`):**
```java
package Week9;

public class SearchNilai22 {
    public static void main(String[] args) {
        int[] nilai = {78, 65, 90, 55, 88, 72};
        int key = 90;
        boolean ditemukan = false;

        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] == key) {
                System.out.println("Nilai " + key + " ditemukan pada indeks ke-" + i);
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Nilai " + key + " tidak ditemukan.");
        }

        System.out.println();
        System.out.println("--- dicoba lagi dengan key = 100 ---");
        key = 100;
        ditemukan = false;
        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] == key) {
                System.out.println("Nilai " + key + " ditemukan pada indeks ke-" + i);
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Nilai " + key + " tidak ditemukan.");
        }
    }
}
```

**Bagian B - Bubble Sort (`SortNilai22.java`):**
```java
package Week9;
import java.util.Arrays;

public class SortNilai22 {
    public static void main(String[] args) {
        int[] nilai = {78, 65, 90, 55, 88, 72};
        System.out.println("Sebelum diurutkan: " + Arrays.toString(nilai));

        for (int i = 0; i < nilai.length - 1; i++) {
            for (int j = 0; j < nilai.length - 1 - i; j++) {
                if (nilai[j] > nilai[j + 1]) {
                    int temp = nilai[j];
                    nilai[j] = nilai[j + 1];
                    nilai[j + 1] = temp;
                }
            }
        }
        System.out.println("Sesudah diurutkan: " + Arrays.toString(nilai));
    }
}
```

#### 2.4.2 Hasil Running / Output

**Bagian A:**
```text
$ java Week9.SearchNilai22
Nilai 90 ditemukan pada indeks ke-2

--- dicoba lagi dengan key = 100 ---
Nilai 100 tidak ditemukan.
```

**Bagian B:**
```text
$ java Week9.SortNilai22
Sebelum diurutkan: [78, 65, 90, 55, 88, 72]
Sesudah diurutkan: [55, 65, 72, 78, 88, 90]
```

#### 2.4.3 Jawaban Pertanyaan / Pertanyaan Refleksi

* **Pertanyaan 1:** Jelaskan maksud dari statement `break;` pada kode Bagian A!
  * **Jawab:** `break;` menghentikan perulangan seketika. Begitu nilai yang dicari ditemukan, tidak perlu lagi memeriksa elemen sisanya, sehingga pencarian lebih efisien dan variabel `ditemukan` sudah bernilai `true`.
* **Pertanyaan 2:** Modifikasi Bagian A agar menerima input banyak elemen, isi array, dan key, lalu mencetak indeks posisi key.
  * **Jawab:** Banyak elemen dibaca lebih dulu untuk membuat array, isi array diisi lewat perulangan `Scanner`, kemudian key dicari dengan linear search dan indeksnya dicetak.
* **Pertanyaan 3:** Modifikasi agar pesan "Nilai yang dicari tidak ditemukan" lebih informatif.
  * **Jawab:** Pesan diubah menjadi menyebut nilai yang dicari dan ukuran array (lihat kode di bawah, bagian `if (!ditemukan)`).
* **Pertanyaan 4:** Jelaskan langkah demi langkah cara kerja bubble sort pada Bagian B menggunakan data `{78, 65, 90, 55, 88, 72}`.
  * **Jawab:** Bubble sort membandingkan dua elemen bersebelahan (`nilai[j]` dan `nilai[j + 1]`) dan menukarnya jika urutannya salah (kiri lebih besar). Setiap putaran luar (`i`) membuat elemen terbesar "mengapung" ke posisi paling kanan, sehingga batas pembanding (`length - 1 - i`) makin pendek.

| Putaran | Perbandingan dan penukaran | Kondisi array |
|---------|----------------------------|---------------|
| Awal | - | `[78, 65, 90, 55, 88, 72]` |
| i = 0 | 78>65 tukar; 78<90 tetap; 90>55 tukar; 90>88 tukar; 90>72 tukar | `[65, 78, 55, 88, 72, 90]` |
| i = 1 | 65<78 tetap; 78>55 tukar; 78<88 tetap; 88>72 tukar | `[65, 55, 78, 72, 88, 90]` |
| i = 2 | 65>55 tukar; 65<78 tetap; 78>72 tukar | `[55, 65, 72, 78, 88, 90]` |
| i = 3 | 55<65 tetap; 65<72 tetap | `[55, 65, 72, 78, 88, 90]` |
| i = 4 | 55<65 tetap | `[55, 65, 72, 78, 88, 90]` |

  Hasil akhir: `[55, 65, 72, 78, 88, 90]` (terurut naik).
* **Pertanyaan 5:** Modifikasi Bagian B agar mengurutkan dari terbesar ke terkecil (*descending*).
  * **Jawab:** Cukup membalik tanda pembanding pada `if`, dari `nilai[j] > nilai[j + 1]` menjadi `nilai[j] < nilai[j + 1]`.

**Kode modifikasi Pertanyaan 2 dan 3 (`SearchNilaiModif22.java`):**
```java
package Week9;
import java.util.Scanner;

// Pertanyaan Percobaan 4 no. 2 dan 3:
// banyak elemen, isi array, dan key dari input; pesan "tidak ditemukan" lebih informatif.
public class SearchNilaiModif22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan banyaknya elemen array: ");
        int n = input.nextInt();
        if (n <= 0) {
            System.out.println("Banyaknya elemen harus lebih dari 0.");
            input.close();
            return;
        }

        int[] nilai = new int[n];
        for (int i = 0; i < nilai.length; i++) {
            System.out.print("Masukkan nilai ke-" + (i + 1) + ": ");
            nilai[i] = input.nextInt();
        }

        System.out.print("Masukkan nilai yang dicari (key): ");
        int key = input.nextInt();

        boolean ditemukan = false;
        for (int i = 0; i < nilai.length; i++) {
            if (nilai[i] == key) {
                System.out.println("Nilai " + key + " ditemukan pada indeks ke-" + i
                        + " (urutan ke-" + (i + 1) + ")");
                ditemukan = true;
                break;
            }
        }
        if (!ditemukan) {
            System.out.println("Nilai yang dicari tidak ditemukan: nilai " + key
                    + " tidak ada di dalam array yang berisi " + nilai.length + " elemen.");
        }

        input.close();
    }
}
```

**Hasil running modifikasi** (key ditemukan dan tidak ditemukan):
```text
$ java Week9.SearchNilaiModif22
Masukkan banyaknya elemen array: 6
Masukkan nilai ke-1: 78
Masukkan nilai ke-2: 65
Masukkan nilai ke-3: 90
Masukkan nilai ke-4: 55
Masukkan nilai ke-5: 88
Masukkan nilai ke-6: 72
Masukkan nilai yang dicari (key): 88
Nilai 88 ditemukan pada indeks ke-4 (urutan ke-5)
```

```text
$ java Week9.SearchNilaiModif22
Masukkan banyaknya elemen array: 6
Masukkan nilai ke-1: 78
Masukkan nilai ke-2: 65
Masukkan nilai ke-3: 90
Masukkan nilai ke-4: 55
Masukkan nilai ke-5: 88
Masukkan nilai ke-6: 72
Masukkan nilai yang dicari (key): 100
Nilai yang dicari tidak ditemukan: nilai 100 tidak ada di dalam array yang berisi 6 elemen.
```

**Kode modifikasi Pertanyaan 5 (`SortNilaiDesc22.java`):**
```java
package Week9;
import java.util.Arrays;

// Pertanyaan Percobaan 4 no. 5: bubble sort descending (terbesar ke terkecil).
public class SortNilaiDesc22 {
    public static void main(String[] args) {
        int[] nilai = {78, 65, 90, 55, 88, 72};
        System.out.println("Sebelum diurutkan: " + Arrays.toString(nilai));

        for (int i = 0; i < nilai.length - 1; i++) {
            for (int j = 0; j < nilai.length - 1 - i; j++) {
                if (nilai[j] < nilai[j + 1]) { // tanda dibalik dari > menjadi <
                    int temp = nilai[j];
                    nilai[j] = nilai[j + 1];
                    nilai[j + 1] = temp;
                }
            }
        }
        System.out.println("Sesudah diurutkan (descending): " + Arrays.toString(nilai));
    }
}
```

**Hasil running:**
```text
$ java Week9.SortNilaiDesc22
Sebelum diurutkan: [78, 65, 90, 55, 88, 72]
Sesudah diurutkan (descending): [90, 88, 78, 72, 65, 55]
```

---

## 3: TUGAS MANDIRI

Berikut adalah daftar tugas yang dikerjakan pada Jobsheet ini:

- [x] **Tugas 1:** Pengelolaan nilai mahasiswa (input banyak nilai, input per nilai, rata-rata, tertinggi/terendah, status kelulusan).
- [x] **Tugas 2:** Aplikasi pemesanan kafe kampus (pencarian menu dengan linear search, pemesanan, total biaya, daftar pesanan).

### 3.1 Tugas 1 - Pengelolaan Nilai Mahasiswa (`Tugas1NilaiMahasiswa22.java`)
```java
package Week9;
import java.util.Scanner;

// Tugas 1 - Pengelolaan Nilai Mahasiswa
public class Tugas1NilaiMahasiswa22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Banyaknya nilai mahasiswa
        int n;
        do {
            System.out.print("Masukkan banyaknya nilai mahasiswa: ");
            n = input.nextInt();
            if (n <= 0) {
                System.out.println("Banyaknya nilai harus lebih dari 0, coba lagi.");
            }
        } while (n <= 0);

        // 2. Input setiap nilai (validasi 0-100)
        int[] nilai = new int[n];
        int total = 0;
        for (int i = 0; i < nilai.length; i++) {
            int x;
            do {
                System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
                x = input.nextInt();
                if (x < 0 || x > 100) {
                    System.out.println("Nilai harus antara 0 sampai 100, coba lagi.");
                }
            } while (x < 0 || x > 100);
            nilai[i] = x;
            total += x;
        }

        // 3. Rata-rata
        double rata2 = (double) total / nilai.length;

        // 4. Tertinggi dan terendah
        int tertinggi = nilai[0];
        int terendah = nilai[0];
        for (int i = 1; i < nilai.length; i++) {
            if (nilai[i] > tertinggi) tertinggi = nilai[i];
            if (nilai[i] < terendah) terendah = nilai[i];
        }

        // 5. Semua nilai beserta status kelulusan
        System.out.println();
        System.out.println("===== DAFTAR NILAI MAHASISWA =====");
        for (int i = 0; i < nilai.length; i++) {
            String status = (nilai[i] > 70) ? "LULUS" : "TIDAK LULUS";
            System.out.println("Mahasiswa ke-" + (i + 1) + ": " + nilai[i] + " (" + status + ")");
        }

        System.out.println();
        System.out.println("===== RINGKASAN =====");
        System.out.printf("Rata-rata nilai : %.2f%n", rata2);
        System.out.println("Nilai tertinggi : " + tertinggi);
        System.out.println("Nilai terendah  : " + terendah);

        input.close();
    }
}
```

**Hasil running** (5 mahasiswa: 80, 55, 90, 70, 100; nilai 70 berstatus TIDAK LULUS karena syaratnya > 70):
```text
$ java Week9.Tugas1NilaiMahasiswa22
Masukkan banyaknya nilai mahasiswa: 5
Masukkan nilai mahasiswa ke-1: 80
Masukkan nilai mahasiswa ke-2: 55
Masukkan nilai mahasiswa ke-3: 90
Masukkan nilai mahasiswa ke-4: 70
Masukkan nilai mahasiswa ke-5: 100

===== DAFTAR NILAI MAHASISWA =====
Mahasiswa ke-1: 80 (LULUS)
Mahasiswa ke-2: 55 (TIDAK LULUS)
Mahasiswa ke-3: 90 (LULUS)
Mahasiswa ke-4: 70 (TIDAK LULUS)
Mahasiswa ke-5: 100 (LULUS)

===== RINGKASAN =====
Rata-rata nilai : 79.00
Nilai tertinggi : 100
Nilai terendah  : 55
```

### 3.2 Tugas 2 - Aplikasi Pemesanan Kafe Kampus (`Tugas2KafeKampus22.java`)
```java
package Week9;
import java.util.Scanner;

// Tugas 2 - Aplikasi Pemesanan Kafe Kampus
public class Tugas2KafeKampus22 {

    // Linear search tanpa memperhatikan huruf besar/kecil; mengembalikan indeks atau -1
    static int cariMenu(String[] menu, String kunci) {
        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(kunci)) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        java.util.Locale.setDefault(java.util.Locale.forLanguageTag("id-ID")); // pemisah ribuan titik
        Scanner input = new Scanner(System.in);

        String[] menu = {"Nasi Goreng", "Mie Goreng", "Roti Bakar", "Kentang Goreng", "Teh Tarik", "Cappucino", "Chocolate Ice"};
        int[] harga = {15000, 13000, 10000, 12000, 8000, 18000, 20000};

        System.out.println("===== DAFTAR MENU KAFE KAMPUS =====");
        for (int i = 0; i < menu.length; i++) {
            System.out.printf("%d. %-16s Rp %,d%n", (i + 1), menu[i], harga[i]);
        }

        // Fitur pencarian menu
        System.out.println();
        System.out.println("--- Cari Menu ---");
        System.out.print("Masukkan nama menu yang ingin dicari: ");
        String cari = input.nextLine().trim();
        int idx = cariMenu(menu, cari);
        if (idx != -1) {
            System.out.printf("Menu %s tersedia dengan harga Rp %,d%n", menu[idx], harga[idx]);
        } else {
            System.out.println("Maaf, menu \"" + cari + "\" tidak tersedia.");
        }

        // Fitur pemesanan
        System.out.println();
        System.out.println("--- Pemesanan ---");
        int jumlah;
        do {
            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            while (!input.hasNextInt()) {
                input.next();
                System.out.print("Masukkan angka yang valid: ");
            }
            jumlah = input.nextInt();
            if (jumlah <= 0) {
                System.out.println("Jumlah item harus lebih dari 0.");
            }
        } while (jumlah <= 0);
        input.nextLine(); // buang sisa newline

        String[] pesanan = new String[jumlah];   // array nama pesanan (terpisah dari menu)
        int[] hargaPesanan = new int[jumlah];
        int total = 0;

        for (int i = 0; i < jumlah; i++) {
            int pos;
            do {
                System.out.print("Pesanan ke-" + (i + 1) + " (nama menu): ");
                String nama = input.nextLine().trim();
                pos = cariMenu(menu, nama);
                if (pos == -1) {
                    System.out.println("Menu \"" + nama + "\" tidak ada dalam daftar, silakan ulangi.");
                }
            } while (pos == -1);

            pesanan[i] = menu[pos];
            hargaPesanan[i] = harga[pos];
            total += harga[pos];
        }

        // Tampilkan daftar pesanan dan total
        System.out.println();
        System.out.println("============== DAFTAR PESANAN ==============");
        System.out.printf("%-4s %-18s %12s%n", "No", "Menu", "Harga");
        System.out.println("--------------------------------------------");
        for (int i = 0; i < pesanan.length; i++) {
            System.out.printf("%-4d %-18s %12s%n", (i + 1), pesanan[i], String.format("Rp %,d", hargaPesanan[i]));
        }
        System.out.println("--------------------------------------------");
        System.out.printf("%-23s %12s%n", "TOTAL BIAYA", String.format("Rp %,d", total));
        System.out.println("============================================");

        input.close();
    }
}
```

**Hasil running 1** (menu ditemukan, pesanan salah nama diulang, 4 pesanan):
```text
$ java Week9.Tugas2KafeKampus22
===== DAFTAR MENU KAFE KAMPUS =====
1. Nasi Goreng      Rp 15.000
2. Mie Goreng       Rp 13.000
3. Roti Bakar       Rp 10.000
4. Kentang Goreng   Rp 12.000
5. Teh Tarik        Rp 8.000
6. Cappucino        Rp 18.000
7. Chocolate Ice    Rp 20.000

--- Cari Menu ---
Masukkan nama menu yang ingin dicari: teh tarik
Menu Teh Tarik tersedia dengan harga Rp 8.000

--- Pemesanan ---
Masukkan jumlah item yang ingin dipesan: 4
Pesanan ke-1 (nama menu): Nasi Goreng
Pesanan ke-2 (nama menu): soto
Menu "soto" tidak ada dalam daftar, silakan ulangi.
Pesanan ke-2 (nama menu): Cappucino
Pesanan ke-3 (nama menu): Teh Tarik
Pesanan ke-4 (nama menu): Teh Tarik

============== DAFTAR PESANAN ==============
No   Menu                      Harga
--------------------------------------------
1    Nasi Goreng           Rp 15.000
2    Cappucino             Rp 18.000
3    Teh Tarik              Rp 8.000
4    Teh Tarik              Rp 8.000
--------------------------------------------
TOTAL BIAYA                Rp 49.000
============================================
```

**Hasil running 2** (menu yang dicari tidak tersedia):
```text
$ java Week9.Tugas2KafeKampus22
===== DAFTAR MENU KAFE KAMPUS =====
1. Nasi Goreng      Rp 15.000
2. Mie Goreng       Rp 13.000
3. Roti Bakar       Rp 10.000
4. Kentang Goreng   Rp 12.000
5. Teh Tarik        Rp 8.000
6. Cappucino        Rp 18.000
7. Chocolate Ice    Rp 20.000

--- Cari Menu ---
Masukkan nama menu yang ingin dicari: Burger
Maaf, menu "Burger" tidak tersedia.

--- Pemesanan ---
Masukkan jumlah item yang ingin dipesan: 1
Pesanan ke-1 (nama menu): Roti Bakar

============== DAFTAR PESANAN ==============
No   Menu                      Harga
--------------------------------------------
1    Roti Bakar            Rp 10.000
--------------------------------------------
TOTAL BIAYA                Rp 10.000
============================================
```

---

## 4: KESIMPULAN

Array 1 dimensi menyimpan sekumpulan data bertipe sama dalam satu variabel dan diakses melalui indeks yang dimulai dari 0 sampai `length - 1`; mengakses di luar rentang akan menyebabkan `ArrayIndexOutOfBoundsException`. Perulangan `for` dipakai ketika indeks diperlukan (mengisi atau mengubah elemen), sedangkan `foreach` cukup untuk membaca elemen. Operasi dasar seperti total, rata-rata, nilai tertinggi/terendah, linear search, dan bubble sort dapat dibuat dengan perulangan sederhana, dengan catatan pembagian rata-rata perlu casting ke `double` agar hasilnya tidak terpotong. Penerapannya pada studi kasus SIAKAD dan pemesanan kafe kampus menunjukkan bahwa array cocok untuk data yang jumlahnya sudah diketahui sejak awal.