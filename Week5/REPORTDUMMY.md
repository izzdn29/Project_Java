# JOBSHEET 5 - PEMILIHAN 2

**Identitas Mahasiswa:**
* **Nama:** Muhammad Izzuddin Nur N.
* **NIM:** 264107020245
* **Kelas / No. Presensi:** 1I / 22

---

## 1: TUJUAN PRAKTIKUM

Berikut adalah tujuan pelaksanaan praktikum pada bab ini:

1. Mahasiswa mampu menyelesaikan permasalahan/studi kasus menggunakan sintaks pemilihan bersarang.
2. Mahasiswa mampu menerapkan sintaks pemilihan bersarang ke dalam program Java.
3. Mahasiswa mampu menerapkan operator logika `&&`, `||`, dan `!` pada struktur pemilihan.

---

## 2: HASIL PERCOBAAN & ANALISIS

### 2.1 Percobaan 1: Nested IF untuk Mengecek Syarat Ujian Skripsi

Pada percobaan ini, program memeriksa syarat pendaftaran ujian skripsi secara bertingkat: status bebas kompen pada level pertama, kemudian jumlah log bimbingan Pembimbing 1 (minimal 8) dan Pembimbing 2 (minimal 4) pada level kedua.

#### 2.1.1 Kode Program Java
```java
// nestedUjianSkripsi22.java
import java.util.Scanner;

public class nestedUjianSkripsi22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String pesan;

        System.out.print("Apakah mahasiswa sudah bebas kompen? (Ya/Tidak): ");
        String bebasKompen = sc.nextLine().trim();

        System.out.print("Masukkan jumlah log bimbingan Pembimbing 1: ");
        int bimbinganP1 = sc.nextInt();
        System.out.print("Masukkan jumlah log bimbingan Pembimbing 2: ");
        int bimbinganP2 = sc.nextInt();

        if (bebasKompen.equalsIgnoreCase("Ya")) {
            if (bimbinganP1 >= 8 && bimbinganP2 >= 4) {
                pesan = "Semua syarat terpenuhi. Mahasiswa boleh mendaftar ujian skripsi";
            } else if (bimbinganP1 < 8 && bimbinganP2 < 4) {
                pesan = "Gagal! Log bimbingan P1 kurang dari 8 kali dan P2 kurang dari 4 kali";
            } else if (bimbinganP1 < 8) {
                pesan = "Gagal! Log bimbingan P1 belum mencapai 8 kali";
            } else {
                pesan = "Gagal! Log bimbingan P2 belum mencapai 4 kali";
            }
        } else {
            pesan = "Gagal! Mahasiswa masih memiliki tanggungan kompen";
        }
        System.out.println(pesan);
    }
}
```

#### 2.1.2 Hasil Running / Screenshot Output
Berikut adalah tampilan *output* setelah program dijalankan (input: `ya`, `6`, `5`):

![Output Percobaan 1](images/5.PERCOBAAN%202.1.1.png)

```
Apakah mahasiswa sudah bebas kompen? (Ya/Tidak): ya
Masukkan jumlah log bimbingan Pembimbing 1: 6
Masukkan jumlah log bimbingan Pembimbing 2: 5
Gagal! Log bimbingan P1 belum mencapai 8 kali
```

#### 2.1.3 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Apa yang terjadi jika mahasiswa menjawab "No" pada pertanyaan bebas kompen? Mengapa demikian?
  * **Jawab:** Muncul pesan "Gagal! Mahasiswa masih memiliki tanggungan kompen". Karena "No" tidak sama dengan "Ya", kondisi `equalsIgnoreCase("Ya")` bernilai `false` sehingga program masuk ke `else` terluar dan log bimbingan tidak diperiksa.
* **Pertanyaan 2:** Jelaskan maksud dari potongan kode `if (bimbinganP1 >= 8 && bimbinganP2 >= 4) {`
  * **Jawab:** Kondisi bernilai `true` hanya jika bimbingan P1 minimal 8 **dan** bimbingan P2 minimal 4 (kedua syarat harus terpenuhi sekaligus).
* **Pertanyaan 3:** Bagaimana alur pemeriksaan syarat mahasiswa dari awal sampai akhir?
  * **Jawab:**
    1. Cek kompen. Jika bukan "Ya" → gagal karena tanggungan kompen.
    2. Jika "Ya", cek P1 ≥ 8 dan P2 ≥ 4 → semua syarat terpenuhi, boleh mendaftar.
    3. Jika tidak, cek P1 < 8 dan P2 < 4 → gagal, kedua log kurang.
    4. Jika tidak, cek P1 < 8 → gagal, log P1 kurang.
    5. Selain itu → gagal, log P2 kurang.

---

### 2.2 Percobaan 2: Operator Logika untuk Menentukan Akses WiFi Kampus

Percobaan ini mempraktikkan operator logika `&&`, `||`, dan `!` untuk menentukan akses WiFi: pengguna harus mahasiswa atau dosen, dan akunnya tidak diblokir.

#### 2.2.1 Tabel Pengujian Parameter Output

Berikut adalah hasil uji coba program dengan beberapa variasi masukan:

| No | Input Parameter (mahasiswa, dosen, akunDiblokir) | Output yang Dihasilkan | Hasil Akses |
| :---: | :--- | :--- | :---: |
| 1 | `true, false, false` | "Akses WiFi diberikan" | Diberikan |
| 2 | `false, true, false` | "Akses WiFi diberikan" | Diberikan |
| 3 | `true, false, true` | "Akses WiFi ditolak" | Ditolak |
| 4 | `false, false, false` | "Akses WiFi ditolak" | Ditolak |

#### 2.2.2 Kode Program Java
```java
// operatorLogikaWifi22.java
import java.util.Scanner;

public class operatorLogikaWifi22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean mahasiswa;
        boolean dosen;
        boolean akunDiblokir;

        System.out.print("Apakah pengguna mahasiswa? (true/false): ");
        mahasiswa = sc.nextBoolean();
        System.out.print("Apakah pengguna dosen? (true/false): ");
        dosen = sc.nextBoolean();
        System.out.print("Apakah akun sedang diblokir? (true/false): ");
        akunDiblokir = sc.nextBoolean();

        if ((mahasiswa || dosen) && !akunDiblokir) {
            System.out.println("Akses WiFi diberikan");
        } else {
            System.out.println("Akses WiFi ditolak");
        }
    }
}
```

#### 2.2.3 Hasil Running / Screenshot Output
Uji 1 (`true, false, false`):

![Output Percobaan 2 Uji 1](images/uji1.png)

Uji 2 (`false, true, false`):

![Output Percobaan 2 Uji 2](images/uji2.png)

Uji 3 (`true, false, true`):

![Output Percobaan 2 Uji 3](images/uji3.png)

Uji 4 (`false, false, false`):

![Output Percobaan 2 Uji 4](images/uji4.png)

#### 2.2.4 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Jelaskan fungsi operator `||`, `&&`, dan `!` pada kondisi program tersebut.
  * **Jawab:** `||` (OR) bernilai true jika salah satu antara mahasiswa atau dosen true. `&&` (AND) mensyaratkan kedua sisi true (berstatus mahasiswa/dosen dan akun tidak diblokir). `!` (NOT) membalik nilai `akunDiblokir`, sehingga true jika akun tidak diblokir.
* **Pertanyaan 2:** Mengapa pengguna dosen tetap dapat memperoleh akses ketika nilai mahasiswa = false?
  * **Jawab:** Karena operator `||` cukup membutuhkan satu operand true. `false || true` bernilai `true`, dan akun tidak diblokir, sehingga akses diberikan.
* **Pertanyaan 3:** Ubah operator `||` menjadi `&&`. Jalankan kembali dengan data uji 1 dan 2. Apa yang terjadi dan mengapa?
  * **Jawab:** Kedua uji menjadi "Akses WiFi ditolak". Dengan `&&`, pengguna harus mahasiswa **dan** dosen sekaligus, sedangkan pada uji 1 dan 2 hanya salah satu yang true.

  ![Output Percobaan 2 dengan operator &&](images/2.2.4.png)
* **Pertanyaan 4:** Pada ekspresi `mahasiswa || dosen`, kapan kondisi `dosen` tidak perlu dievaluasi?
  * **Jawab:** Saat `mahasiswa` bernilai `true`. Menurut short-circuit evaluation, hasil OR sudah pasti `true` sehingga `dosen` dilewati.
* **Pertanyaan 5:** Pada ekspresi `(mahasiswa || dosen) && !akunDiblokir`, kapan `!akunDiblokir` tidak perlu dievaluasi?
  * **Jawab:** Saat `(mahasiswa || dosen)` bernilai `false`. Hasil AND sudah pasti `false` sehingga `!akunDiblokir` dilewati.

---

### 2.3 Percobaan 3: Nested IF dan Operator Logika untuk Menentukan Akses Laboratorium

Percobaan ini menggabungkan pemilihan bersarang dengan operator logika. Level pertama memeriksa status mahasiswa (aktif dan tidak disanksi), level kedua memeriksa izin dosen atau status asisten lab.

#### 2.3.1 Kode Program Java
```java
// nestedAksesLab22.java
import java.util.Scanner;

public class nestedAksesLab22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean mahasiswaAktif;
        boolean sedangDisanksi;
        boolean punyaIzinDosen;
        boolean asistenLab;

        System.out.print("Apakah mahasiswa aktif? (true/false): ");
        mahasiswaAktif = sc.nextBoolean();
        System.out.print("Apakah sedang disanksi? (true/false): ");
        sedangDisanksi = sc.nextBoolean();
        System.out.print("Apakah punya izin dosen? (true/false): ");
        punyaIzinDosen = sc.nextBoolean();
        System.out.print("Apakah asisten lab? (true/false): ");
        asistenLab = sc.nextBoolean();

        if (mahasiswaAktif && !sedangDisanksi) {
            if (punyaIzinDosen || asistenLab) {
                System.out.println("Akses laboratorium diberikan");
            } else {
                System.out.println("Akses ditolak: membutuhkan izin dosen atau status asisten lab");
            }
        } else {
            System.out.println("Akses ditolak: status mahasiswa tidak memenuhi syarat");
        }
    }
}
```

#### 2.3.2 Tabel Pengujian Parameter Output

| No | mahasiswaAktif | sedangDisanksi | punyaIzinDosen | asistenLab | Output yang Dihasilkan | Hasil Akses |
| :---: | :---: | :---: | :---: | :---: | :--- | :---: |
| 1 | `true` | `false` | `true` | `false` | "Akses laboratorium diberikan" | Diberikan |
| 2 | `true` | `false` | `false` | `true` | "Akses laboratorium diberikan" | Diberikan |
| 3 | `true` | `false` | `false` | `false` | "Akses ditolak: membutuhkan izin dosen atau status asisten lab" | Ditolak |
| 4 | `false` | `false` | `true` | `true` | "Akses ditolak: status mahasiswa tidak memenuhi syarat" | Ditolak |
| 5 | `true` | `true` | `true` | `true` | "Akses ditolak: status mahasiswa tidak memenuhi syarat" | Ditolak |

#### 2.3.3 Hasil Running / Screenshot Output
Uji 1 (`true, false, true, false`):

![Output Percobaan 3 Uji 1](images/lab1.png)

Uji 2 (`true, false, false, true`):

![Output Percobaan 3 Uji 2](images/lab2.png)

Uji 3 (`true, false, false, false`):

![Output Percobaan 3 Uji 3](images/lab3.png)

Uji 4 (`false, false, true, true`):

![Output Percobaan 3 Uji 4](images/lab4.png)

Uji 5 (`true, true, true, true`):

![Output Percobaan 3 Uji 5](images/lab5.png)

#### 2.3.4 Jawaban Pertanyaan / Pertanyaan Refleksi
* **Pertanyaan 1:** Mengapa pemeriksaan `punyaIzinDosen || asistenLab` ditempatkan di dalam IF pertama?
  * **Jawab:** Karena syarat izin/asisten hanya relevan jika status mahasiswa sudah memenuhi syarat (aktif dan tidak disanksi). Ini membuat pemeriksaan bertahap dan terurut.
* **Pertanyaan 2:** Jelaskan fungsi operator `&&`, `||`, dan `!` pada program tersebut.
  * **Jawab:** `&&` mensyaratkan mahasiswa aktif dan tidak disanksi sekaligus. `||` cukup mensyaratkan salah satu dari izin dosen atau asisten lab. `!` membalik `sedangDisanksi` sehingga true jika tidak disanksi.
* **Pertanyaan 3:** Apakah syarat akses dapat ditulis menjadi satu kondisi `mahasiswaAktif && !sedangDisanksi && (punyaIzinDosen || asistenLab)`?
  * **Jawab:** Bisa, dan keputusan akhirnya sama (akses diberikan hanya jika ketiga bagian true). Bedanya, satu kondisi tidak bisa membedakan penyebab penolakan.
* **Pertanyaan 4:** Apa keuntungan Nested IF dibandingkan satu IF jika perlu alasan penolakan berbeda?
  * **Jawab:** Nested IF memisahkan penyebab penolakan per level sehingga pesan alasan bisa berbeda dan spesifik, dengan alur yang lebih mudah dibaca.
* **Pertanyaan 5:** Buat satu kombinasi masukan yang menyebabkan akses ditolak pada level pertama dan satu pada level kedua.
  * **Jawab:** Level pertama: `mahasiswaAktif=false, sedangDisanksi=false, punyaIzinDosen=true, asistenLab=false`. Level kedua: `mahasiswaAktif=true, sedangDisanksi=false, punyaIzinDosen=false, asistenLab=false`.

---

## 3: TUGAS MANDIRI

Berikut adalah daftar tugas yang dikerjakan pada Jobsheet ini:

- [x] **Tugas 1:** Implementasi flowchart sistem diskon toko buku ke program Java dengan Nested IF.
- [x] **Tugas 2:** Membuat program seleksi calon asisten praktikum (`tugas2SeleksiAsisten22.java`).

### 3.1 Implementasi Kode Tugas

**Tugas 1 - Sistem Diskon Toko Buku**



```java
// tugas1DiskonTokoBuku22.java
import java.util.Scanner;

public class tugas1DiskonTokoBuku22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Program mengasumsikan hari ini hari Rabu (hari diskon toko buku)
        System.out.print("Masukkan jenis buku (kamus/novel/lainnya): ");
        String jenis = sc.nextLine().trim();
        System.out.print("Masukkan jumlah buku: ");
        int jumlah = sc.nextInt();
        System.out.print("Masukkan harga per buku: Rp");
        double harga = sc.nextDouble();

        if (jumlah > 0 && harga > 0) {
            double persenDiskon;

            if (jenis.equalsIgnoreCase("kamus")) {
                if (jumlah > 2) {
                    persenDiskon = 12;
                } else {
                    persenDiskon = 10;
                }
            } else if (jenis.equalsIgnoreCase("novel")) {
                if (jumlah > 3) {
                    persenDiskon = 9;
                } else {
                    persenDiskon = 8;
                }
            } else {
                if (jumlah > 3) {
                    persenDiskon = 5;
                } else {
                    persenDiskon = 0;
                }
            }

            double totalBelanja = harga * jumlah;
            double jumlahDiskon = totalBelanja * persenDiskon / 100;
            double totalBayar = totalBelanja - jumlahDiskon;

            System.out.printf("Diskon       : %.0f%%%n", persenDiskon);
            System.out.printf("Jumlah diskon: Rp%.0f%n", jumlahDiskon);
            System.out.printf("Total bayar  : Rp%.0f%n", totalBayar);
        } else {
            System.out.println("Input tidak valid: jumlah dan harga buku harus lebih dari 0");
        }
    }
}
```

Hasil running Tugas 1 (contoh: `kamus`, `3`, `50000`):

![Output Tugas 1](images/tugas1.png)

**Tugas 2 - Seleksi Calon Asisten Praktikum**

```java
// tugas2SeleksiAsisten22.java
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
```

Skenario pengujian Tugas 2:

| No | aktif | disanksi | nilaiDasPro | sertifikat | nilaiWawancara | Output |
| :---: | :---: | :---: | :---: | :---: | :---: | :--- |
| 1 | `false` | `false` | - | - | - | Gagal: mahasiswa tidak berstatus aktif |
| 2 | `true` | `true` | - | - | - | Gagal: mahasiswa sedang mendapat sanksi akademik |
| 3 | `true` | `false` | `70` | `false` | - | Gagal: nilai Dasar Pemrograman kurang dari 80 dan tidak memiliki sertifikat kompetensi |
| 4 | `true` | `false` | `85` | `false` | `70` | Gagal wawancara: nilai wawancara kurang dari 75 |
| 5 | `true` | `false` | `70` | `true` | `80` | Selamat! Anda diterima sebagai asisten praktikum |

Hasil running Tugas 2:

Skenario 1:

![Output Tugas 2 Skenario 1](images/selek1.png)

Skenario 2:

![Output Tugas 2 Skenario 2](images/selek2.png)

Skenario 3:

![Output Tugas 2 Skenario 3](images/selek3.png)

Skenario 4:

![Output Tugas 2 Skenario 4](images/selek4.png)

Skenario 5:

![Output Tugas 2 Skenario 5](images/selek5.png)

---

## 4: KESIMPULAN

Nested IF membuat program memeriksa syarat tingkat demi tingkat, sehingga setiap kegagalan menampilkan alasannya sendiri. Operator logika `&&`, `||`, dan `!` menggabungkan beberapa kondisi dalam satu ekspresi, dan short-circuit evaluation melewati sisa kondisi ketika hasilnya sudah pasti. Ketiga percobaan dan dua tugas menunjukkan bahwa gabungan keduanya menghasilkan alur program yang terstruktur dan mudah dibaca.