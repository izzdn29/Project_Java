# JOBSHEET 4 - PEMILIHAN 1

**Identitas Mahasiswa:**
* **Nama:** Muhammad Izzuddin Nur N.
* **NIM:** 264107020245
* **Kelas / No. Presensi:** 1I / 22

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa mampu menyelesaikan permasalahan/studi kasus menggunakan sintaks
pemilihan sederhana
2. Mahasiswa mampu menerapkan sintaks pemilihan sederhana ke dalam program Java

---

## 2: PRAKTIKUM

### 2.1 Percobaan 1:  Penerapan IF dan IF-ELSE untuk Mencetak KRS

Pada percobaan ini SIAKAD memeriksa status pembayaran UKT mahasiswa. Jika UKT sudah lunas, sistem menampilkan KRS untuk dicetak. Program menerapkan kondisi `if` dan `if-else`.

#### 2.1.1 Kode Program Java
```java
import java.util.Scanner;

public class PemilihanIf22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Cetak KRS SIAKAD ---");
        System.out.print("Apakah UKT sudah lunas? (true/false): ");
        boolean uktLunas = sc.nextBoolean();

        if (uktLunas) {
            System.out.println("Pembayaran UKT terverifikasi");
            System.out.println("Silakan cetak KRS dan minta tanda tangan DPA");
        }
    }
}
```

#### 2.1.2 Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Contoh Gambar Output Percobaan 1](images/Percobaan%202.1.1.png)

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Nilai apa yang harus dimasukkan agar kedua baris di dalam blok IF ikut tercetak?
Jelaskan mengapa hanya nilai tersebut yang diterima!
  * **Jawab:** Nilai yang harus dimasukkan adalah true. Variabel uktLunas bertipe boolean, dan nextBoolean() hanya menerima teks true atau false. Blok IF dijalankan hanya ketika kondisi uktLunas bernilai true, jadi hanya input true yang membuat kedua baris di dalam blok tercetak.
* **Pertanyaan 2:** Jalankan program, lalu masukkan false. Baris mana saja yang tercetak dan baris mana
yang tidak? Jelaskan alur eksekusinya ketika kondisi IF bernilai false!
  * **Jawab:** Dengan input false, baris yang tercetak hanya --- Cetak KRS SIAKAD --- dan prompt pertanyaan UKT beserta nilai yang diketik. Dua baris di dalam blok IF tidak tercetak. Alurnya: program menerima input, mengevaluasi if (uktLunas) menjadi false, melompati seluruh blok IF, lalu program selesai karena tidak ada perintah setelahnya.
* **Pertanyaan 3:** Jalankan program, lalu masukkan TRUE (huruf kapital) dan ya. Apa yang terjadi pada
masing-masing input? Jika program berhenti dengan error, jelaskan penyebabnya!
    * **Jawab:** TRUE: diterima tanpa error. Scanner.nextBoolean() tidak membedakan huruf besar dan kecil.
ya: program berhenti dengan java.util.InputMismatchException karena tidak cocok dengan pola boolean (true atau false).
* **Pertanyaan 4:** Sistem perlu memberikan informasi apabila pengguna memasukkan nilai false, maka
terdapat keluaran "Registrasi ditolak. Silakan lunasi UKT terlebih dahulu". Modifikasi
program tersebut dengan menambahkan struktur ELSE, lalu tunjukkan hasil run untuk
input true dan false!
    * **Jawab:** Program dimodifikasi dengan menambahkan ELSE:

```java
import java.util.Scanner;

public class PemilihanIf22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Cetak KRS SIAKAD ---");
        System.out.print("Apakah UKT sudah lunas? (true/false): ");
        boolean uktLunas = sc.nextBoolean();

        if (uktLunas) {
            System.out.println("Pembayaran UKT terverifikasi");
            System.out.println("Silakan cetak KRS dan minta tanda tangan DPA");
        } else {
            System.out.println("Registrasi ditolak. Silakan lunasi UKT terlebih dahulu");
        }
    }
}
```

Hasil run input true:

![Hasil run true](images/2.1.1%20TRUE.png)

Hasil run input false:

![Hasil run false](images/2.1.1%20FALSE.png)

---

### 2.2 Percobaan 2:  SWITCH-CASE untuk Mencetak KRS

Pada percobaan ini SIAKAD memeriksa semester mahasiswa saat ini, lalu menampilkan KRS semester tersebut. Program menerapkan `switch-case` untuk memilih keluaran berdasarkan nilai semester.

#### 2.2.1 Kode Program Java
```java
import java.util.Scanner;

public class PemilihanSwitch22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Cetak KRS SIAKAD ---");
        System.out.print("Masukkan semester saat ini: ");
        int semester = sc.nextInt();

        switch (semester) {
            case 1:
                System.out.println("KRS Semester 1 ditampilkan");
                break;
            case 2:
                System.out.println("KRS Semester 2 ditampilkan");
                break;
            case 3:
                System.out.println("KRS Semester 3 ditampilkan");
                break;
            case 4:
                System.out.println("KRS Semester 4 ditampilkan");
                break;
            case 5:
                System.out.println("KRS Semester 5 ditampilkan");
                break;
            case 6:
                System.out.println("KRS Semester 6 ditampilkan");
                break;
            case 7:
                System.out.println("KRS Semester 7 ditampilkan");
                break;
            case 8:
                System.out.println("KRS Semester 8 ditampilkan");
                break;
            default:
                System.out.println("Semester tidak valid");
        }
    }
}
```

#### 2.2.2 Hasil Running / Screenshot Output
Berikut adalah contoh tampilan *output* setelah program dijalankan:

![Contoh Gambar Output Percobaan 2](images//Percobaan%202.2.2.png)

#### 2.2.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Hapus perintah break; pada case 5, lalu compile dan jalankan kembali program dengan
masukan 5. Tuliskan keluaran yang muncul, lalu jelaskan apa fungsi break pada struktur
SWITCH-CASE berdasarkan hasil percobaan Anda! Kembalikan kode seperti semula
setelah selesai.
    * **Jawab:** Tanpa break di case 5, input 5 mencetak "KRS Semester 5 ditampilkan" lalu "KRS Semester 6 ditampilkan". break menghentikan switch agar case berikutnya tidak ikut jalan (fall-through)
* **Pertanyaan 2:** Jalankan program dengan masukan 10, lalu dengan masukan 0. Apa keluaran yang
muncul pada kedua percobaan tersebut? Berdasarkan hasil itu, jelaskan peran default
dan apa yang akan terjadi pada program jika bagian default dihapus!
    * **Jawab:** Input 10 dan 0 sama-sama mencetak "Semester tidak valid". default menangani nilai di luar semua case. Tanpa default, tidak ada keluaran.
* **Pertanyaan 3:** Ganti tipe data variabel semester menjadi double, lalu compile programnya. Apakah
program berhasil dicompile? Tuliskan pesan error yang muncul dan jelaskan
penyebabnya. Sebutkan tipe data apa saja yang boleh digunakan sebagai ekspresi pada
switch!
    * **Jawab:** Gagal compile (error possible lossy conversion from double to int atau selector type double is not allowed, tergantung JDK). Switch tidak menerima double. Tipe yang boleh: byte, short, char, int, wrapper-nya, String, dan enum.
* **Pertanyaan 4:** Buat file baru dengan nama PemilihanIfElseNoPresensi.java. Ubah program cetak KRS
yang menggunakan SWITCH-CASE tersebut ke dalam bentuk IF - ELSE IF - ELSE, dengan
ketentuan keluaran program harus sama persis dengan versi SWITCH-CASE, termasuk
untuk masukan yang tidak valid. Menurut Anda mana yang lebih mudah dibaca untuk
kasus ini, dan mengapa?
    * **Jawab:** Switch lebih mudah dibaca karena hanya membandingkan satu variabel dengan nilai tetap. Kode versi IF - ELSE IF - ELSE:

```java
import java.util.Scanner;

public class PemilihanIfElse22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Cetak KRS SIAKAD ---");
        System.out.print("Masukkan semester saat ini: ");
        int semester = sc.nextInt();

        if (semester == 1) {
            System.out.println("KRS Semester 1 ditampilkan");
        } else if (semester == 2) {
            System.out.println("KRS Semester 2 ditampilkan");
        } else if (semester == 3) {
            System.out.println("KRS Semester 3 ditampilkan");
        } else if (semester == 4) {
            System.out.println("KRS Semester 4 ditampilkan");
        } else if (semester == 5) {
            System.out.println("KRS Semester 5 ditampilkan");
        } else if (semester == 6) {
            System.out.println("KRS Semester 6 ditampilkan");
        } else if (semester == 7) {
            System.out.println("KRS Semester 7 ditampilkan");
        } else if (semester == 8) {
            System.out.println("KRS Semester 8 ditampilkan");
        } else {
            System.out.println("Semester tidak valid");
        }
    }
}
```

---

## 3: TUGAS MANDIRI

Berikut adalah daftar tugas yang dikerjakan pada Jobsheet ini:

- [x] **Tugas 1:** Mengubah struktur `if-else` menjadi *Ternary Operator*.
- [x] **Tugas 2:** Membuat program berdasarkan *Flowchart* penentuan SKS.
- [x] **Tugas 3:** Mengimplementasikan studi kasus parkir & antrean.

### 3.1 Implementasi Kode Tugas

```java
import java.util.Scanner;

public class Tugas1Pemilihan22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Cetak KRS SIAKAD ---");
        System.out.print("Apakah UKT sudah lunas? (true/false): ");
        boolean uktLunas = sc.nextBoolean();

        String pesan = uktLunas
                ? "Pembayaran UKT terverifikasi\nSilakan cetak KRS dan minta tanda tangan DPA"
                : "Registrasi ditolak. Silakan lunasi UKT terlebih dahulu";

        System.out.println(pesan);
    }
}
```

![Hasil run Tugas 1](images/TUGAS%203.1.png)

Ternary cocok untuk keputusan dua arah yang menghasilkan satu nilai. Pakai IF-ELSE jika cabangnya berisi banyak perintah atau lebih dari dua kemungkinan.

### 3.2 Implementasi Flowchart Validasi SKS

```java
import java.util.Scanner;

public class Tugas2Pemilihan22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah SKS: ");
        int jumlahSks = sc.nextInt();

        if (jumlahSks > 24) {
            System.out.println("Melebihi batas");
        } else {
            System.out.println("KRS valid");
        }
    }
}
```

![Hasil run Tugas 2](images/TUGAS%203.2.png)

### 3.3 Implementasi Studi Kasus Parkir dan Antrean

#### 3.3.1 Sistem Parkir (IF-ELSE)

Tarif parkir motor di mall dihitung dari lama parkir. Dua jam pertama dikenai Rp 2.000. Jika parkir lebih dari 2 jam, tarif dasar ditambah Rp 1.000 untuk setiap jam berikutnya, yaitu `(jam - 2) * 1000`.

```java
import java.util.Scanner;

public class TugasParkir22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Tarif Parkir Motor Mall ---");
        System.out.print("Masukkan lama parkir (jam): ");
        int jam = sc.nextInt();

        int tarifDasar = 2000;
        int tarif;

        if (jam <= 2) {
            tarif = tarifDasar;
        } else {
            tarif = tarifDasar + (jam - 2) * 1000;
        }

        System.out.println("Total tarif parkir: Rp " + tarif);
    }
}
```

Hasil run input 2 jam (tarif dasar):

![Hasil run Parkir 2 jam](images/parkir2.png)

Hasil run input 5 jam (Rp 2.000 + 3 x Rp 1.000 = Rp 5.000):

![Hasil run Parkir 5 jam](images/parkir.png)

IF-ELSE dipakai karena hanya ada dua kemungkinan: parkir sampai 2 jam atau lebih dari 2 jam.

#### 3.3.2 Mesin Antrean Akademik (SWITCH-CASE)

Mahasiswa memasukkan kode layanan 1 sampai 4, lalu mesin menampilkan jenis layanan dan loket tujuan. Kode di luar 1-4 masuk ke `default`.

```java
import java.util.Scanner;

public class TugasAntrean22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Antrean Digital Akademik ---");
        System.out.print("Masukkan kode layanan: ");
        int kode = sc.nextInt();

        switch (kode) {
            case 1:
                System.out.println("Layanan: Legalisir Ijazah");
                System.out.println("Loket: Loket A");
                break;
            case 2:
                System.out.println("Layanan: Surat Keterangan Aktif Kuliah");
                System.out.println("Loket: Loket B");
                break;
            case 3:
                System.out.println("Layanan: Pembayaran UKT");
                System.out.println("Loket: Loket C");
                break;
            case 4:
                System.out.println("Layanan: Pengajuan Cuti Akademik");
                System.out.println("Loket: Loket D");
                break;
            default:
                System.out.println("Kode layanan tidak tersedia");
        }
    }
}
```

Hasil run input 1:

![Hasil run Antrean kode 1](images/antrean1.png)

Hasil run input 9 (kode tidak valid):

![Hasil run Antrean kode 9](images/antrean2.png)

SWITCH-CASE dipakai karena satu variabel (`kode`) dibandingkan dengan nilai tetap 1 sampai 4.

---

## 4: KESIMPULAN

Struktur pemilihan digunakan untuk mengatur alur jalannya program (*flow control*) berdasarkan kondisi atau pilihan pengguna. IF dan IF-ELSE cocok untuk kondisi true/false, SWITCH-CASE cocok untuk satu variabel dengan nilai tetap, dan ternary cocok untuk keputusan dua arah yang menghasilkan satu nilai.
