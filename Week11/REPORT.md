# LAPORAN PRAKTIKUM DASAR PEMROGRAMAN 2026
## JOBSHEET 12 — FUNGSI 1

| | |
|---|---|
| **Nama** | M. Izzuddin Nur N. |
| **Kelas** | 1I |
| **No. Absen** | 22 |
| **Mata Kuliah** | Dasar Pemrograman 2026 (Java) |
| **Institusi** | Politeknik Negeri Malang |

> **Catatan penamaan.** Pada jobsheet, bagian `NoAbsen` diganti dengan nomor absen **22**, sehingga `KafeNoAbsen` menjadi `Cafe22`, `PengunjungCafeNoAbsen` menjadi `PengunjungCafe22`, `HitungBalokNoAbsen` menjadi `HitungBalok22`, dan seterusnya. Semua kelas berada di *package* `Week11`. Karena nomor absen **22 genap**, Tugas 1 memakai varian **`KubusLimas22`**.
>
> Struktur folder: `Week11/*.java` berisi source code final, sedangkan `Week11/images/*.png` berisi gambar output. Kode ada di dalam laporan ini dan juga tersedia sebagai file `.java`.

---

> **Penyesuaian dengan folder pengumpulan.** Laporan ini merujuk pada source code final yang benar-benar disertakan dalam folder `Week11`. Karena setiap percobaan pada jobsheet merupakan tahapan pengembangan, beberapa potongan kode di bagian praktikum ditampilkan sebagai contoh pada tahap tertentu. Implementasi akhir yang digunakan untuk menjalankan program berada pada file Java final berikut: `Cafe22.java`, `PengunjungCafe22.java`, `HitungBalok22.java`, `HitungBalokTanpaFungsi22.java`, `LacakFungsi22.java`, `KubusLimas22.java`, `BankSampah22.java`, dan `RekapLaundry22.java`. Seluruh file menggunakan `package Week11;`. Gambar hasil eksekusi tetap berada di folder `images`.

## 1. Tujuan

1. Memahami penggunaan fungsi *static* pada Java dengan parameter dan nilai kembalian.
2. Membuat program menggunakan fungsi *static* dan mengeksekusinya.
3. Menggunakan parameter *varargs* serta membandingkan program dengan fungsi dan tanpa fungsi.

---

## 2. Praktikum

### 2.1 Percobaan 1 — Fungsi Tanpa Parameter

**Langkah:** membuat *package* `Week11`, *class* `Cafe22`, fungsi `Menu()`, lalu memanggilnya dari `main`.

File final: `Week11/Cafe22.java`

```java
package Week11;

public class Cafe22 {

    public static void Menu() {
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static void main(String[] args) {
        Menu();
    }
}
```
![Output Percobaan 1 — menjalankan Cafe22](images/Percobaan_2_1_Run.png)

*Output Percobaan 1 — menjalankan Cafe22*

#### Pertanyaan 1 — Apakah fungsi tanpa parameter selalu bertipe `void`?

**Tidak.** Ada atau tidaknya parameter tidak menentukan tipe kembalian. Tipe `void` dipakai jika fungsi hanya melakukan suatu aksi (misalnya mencetak) dan tidak mengembalikan nilai. Jika fungsi perlu memberikan hasil kepada pemanggilnya, tipe kembaliannya diganti (`int`, `double`, `String`, `boolean`, dan sebagainya) dan fungsi harus memakai `return`.

Contoh fungsi tanpa parameter yang mengembalikan nilai:

```java
    public static int jumlahMenu() {
        return 6;
    }

    public static void main(String[] args) {
        Menu();
        System.out.println("Jumlah menu tersedia: " + jumlahMenu());
    }
```
![Output pemanggilan jumlahMenu() yang mengembalikan 6](images/Percobaan_2_1_Soal1.png)

*Output pemanggilan jumlahMenu() yang mengembalikan 6*

#### Pertanyaan 2 — `Menu()` dipanggil tiga kali

```java
    public static void main(String[] args) {
        Menu();
        Menu();
        Menu();
    }
```
![Output Menu() yang dipanggil tiga kali](images/Percobaan_2_1_Soal2.png)

*Output Menu() yang dipanggil tiga kali*

| Cara | Rincian | Jumlah baris |
|---|---|---|
| **Dengan fungsi** | definisi `Menu()` 11 baris (1 deklarasi + 9 `println` + 1 penutup) + 3 baris pemanggilan di `main` | **14 baris** |
| **Tanpa fungsi** | 9 baris `println` × 3 kali di dalam `main` | **27 baris** |

**Keuntungan menggunakan fungsi:**

- **Tidak ada pengulangan kode** — daftar menu ditulis sekali, dipakai berkali-kali.
- **Mudah dirawat** — jika harga atau menu berubah, cukup ubah di satu tempat.
- **Lebih mudah dibaca** — nama `Menu()` langsung menjelaskan tujuan baris tersebut.
- **Dapat dipakai ulang** dari bagian program mana pun.

#### Pertanyaan 3 — Menghapus kata kunci `static` pada `Menu()`

Pesan error saat kompilasi:

```text
Cafe22.java:18: error: non-static method Menu() cannot be referenced from a static context
        Menu();
        ^
1 error
```

**Penyebab:** `main` bersifat `static`, artinya milik *class* dan dijalankan tanpa membuat objek. Method tanpa `static` adalah *method instance* yang hanya bisa dipanggil melalui sebuah objek (`new Cafe22().Menu();`). Di dalam konteks `static` tidak ada objek (`this`), sehingga `Menu()` tidak dapat dipanggil langsung dan compiler menolaknya. Solusinya: menambahkan kembali `static`, atau memanggil lewat objek.

#### Pertanyaan 4 — Fungsi `Menu()` dipindah ke bawah `main`

```java
package Week11;

public class Cafe22 {

    public static void main(String[] args) {
        Menu();
    }

    public static void Menu() {
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }
}
```
![Output setelah Menu() dipindah ke bawah main — hasil tidak berubah](images/Percobaan_2_1_Soal4.png)

*Output setelah Menu() dipindah ke bawah main — hasil tidak berubah*

**Hasilnya tidak berubah.** Alur eksekusi program:

1. **Kompilasi** — `javac` membaca seluruh isi *class* dan mencatat semua fungsi yang ada, baik yang ditulis di atas maupun di bawah, sehingga urutan penulisan tidak menjadi masalah.
2. **Dijalankan** — JVM memuat *class* `Week11.Cafe22`.
3. JVM mencari fungsi `public static void main(String[] args)` sebagai **titik masuk** program.
4. Baris pertama `main`, yaitu `Menu();`, dieksekusi dan kendali berpindah ke fungsi `Menu()`.
5. Sembilan perintah `println` di `Menu()` dijalankan sehingga daftar menu tampil di layar.
6. Setelah `Menu()` selesai, kendali kembali ke `main`; karena tidak ada baris lagi, program berhenti.

**Mengapa urutan penulisan tidak berpengaruh:** urutan penulisan fungsi hanya menentukan posisinya di file, sedangkan urutan eksekusi ditentukan oleh **alur pemanggilan** yang selalu dimulai dari `main`. Sebuah fungsi hanya dijalankan ketika ada baris yang memanggilnya.

---

### 2.2 Percobaan 2 — Fungsi dengan Parameter

**Langkah:** `Menu` diubah menjadi `Menu(String namaPelanggan, boolean isMember)`, lalu dipanggil dari `main` dengan `Menu("Andi", true)`.

File final: `Week11/Cafe22.java`

```java
package Week11;

public class Cafe22 {

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static void main(String[] args) {
        Menu("Andi", true);
    }
}
```
![Output Menu("Andi", true)](images/Percobaan_2_2_Andi_true.png)

*Output Menu("Andi", true)*
Pemanggilan diubah menjadi `Menu("Budi", false)` (`Week11/Cafe22.java`, hanya isi `main` yang berubah):

```java
    public static void main(String[] args) {
        Menu("Budi", false);
    }
```
![Output Menu("Budi", false)](images/Percobaan_2_2_Budi_false.png)

*Output Menu("Budi", false)*

#### Pertanyaan 1 — Kegunaan parameter

Parameter membuat sebuah fungsi **fleksibel**: kode fungsi sama, tetapi perilakunya mengikuti data yang dikirim saat dipanggil.

- `namaPelanggan` menentukan **teks sapaan** — `Selamat datang, Andi!` pada pemanggilan pertama dan `Selamat datang, Budi!` pada pemanggilan kedua.
- `isMember` menentukan **percabangan** `if (isMember)` — saat `true`, pesan *"Anda adalah member, dapatkan diskon 10%..."* tampil; saat `false`, pesan itu **tidak** tampil.

| Pemanggilan | Sapaan | Pesan diskon member |
|---|---|---|
| `Menu("Andi", true)` | Selamat datang, Andi! | Tampil |
| `Menu("Budi", false)` | Selamat datang, Budi! | Tidak tampil |

#### Pertanyaan 2 — Parameter vs argumen

- **Parameter** adalah variabel yang dideklarasikan di tanda kurung definisi fungsi: `String namaPelanggan` dan `boolean isMember` pada `Menu(String namaPelanggan, boolean isMember)`. Ia berperan sebagai "wadah" yang menunggu nilai.
- **Argumen** adalah nilai nyata yang dikirim saat fungsi dipanggil: `"Andi"` dan `true` pada `Menu("Andi", true)`.

Saat pemanggilan terjadi, `"Andi"` disalin ke `namaPelanggan` dan `true` disalin ke `isMember`, dipasangkan berdasarkan **urutan**.

#### Pertanyaan 3 — Pemanggilan `Menu()` dan `Menu(true, "Andi")`

**`Menu()`:**

```text
Cafe22.java:24: error: method Menu in class Cafe22 cannot be applied to given types;
        Menu();
        ^
  required: String,boolean
  found:    no arguments
  reason: actual and formal argument lists differ in length
1 error
```
**`Menu(true, "Andi")`:**

```text
Cafe22.java:24: error: incompatible types: boolean cannot be converted to String
        Menu(true, "Andi");
             ^
Note: Some messages have been simplified; recompile with -Xdiags:verbose to get full output
1 error
```

**Aturan yang harus dipenuhi argumen saat memanggil fungsi:**

1. **Jumlah** argumen harus sama dengan jumlah parameter (error pertama).
2. **Urutan** argumen harus sesuai urutan parameter.
3. **Tipe data** tiap argumen harus cocok (atau dapat dikonversi) dengan tipe parameter pada posisi yang sama (error kedua: `boolean` tidak dapat menjadi `String`).

#### Pertanyaan 4 — Tambah parameter `jamKunjung` dan input dengan `Scanner`

File final: `Week11/Cafe22.java` (implementasi tahap ini digabungkan dengan percobaan kafe lainnya).

```java
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String namaPelanggan = sc.nextLine();

        System.out.print("Apakah pelanggan member? (y/n): ");
        String jawab = sc.nextLine();
        boolean isMember = jawab.equalsIgnoreCase("y");

        System.out.print("Masukkan jam kunjung (0-23): ");
        int jamKunjung = sc.nextInt();

        Menu(namaPelanggan, isMember, jamKunjung);
    }
```
![Pengujian pelanggan "Budi", member, datang pukul 15](images/Percobaan_2_2_Soal4.png)

*Pengujian pelanggan "Budi", member, datang pukul 15*

Pelanggan Budi (member) yang datang pukul 15 mendapat sapaan, pesan diskon member, **dan** pesan *Happy Hour* karena 15 berada dalam rentang 14–16.

#### Pertanyaan 5 — Program `ubahNama()`

File: `Contoh kode untuk pertanyaan (ditampilkan di laporan)`

```java
package Week11;

public class UbahNama22 {

    public static void ubahNama(String nama) {
        nama = "Tamu";
        System.out.println("Di dalam fungsi: " + nama);
    }

    public static void main(String[] args) {
        String nama = "Andi";
        ubahNama(nama);
        System.out.println("Di main: " + nama);
    }
}
```
![Output program ubahNama()](images/Percobaan_2_2_Soal5.png)

*Output program ubahNama()*

**Output:**

```text
Di dalam fungsi: Tamu
Di main: Andi
```

**Penjelasan:** Java memakai *pass by value*: saat `ubahNama(nama)` dipanggil, yang dikirim adalah **salinan nilai** variabel `nama` dari `main`. Parameter `nama` di dalam `ubahNama()` adalah variabel **lokal tersendiri** yang hanya hidup selama fungsi berjalan. Perintah `nama = "Tamu"` hanya mengubah variabel lokal itu, sedangkan `nama` di `main` tetap bernilai `"Andi"`.

**Kesimpulan:** parameter **tidak sama** dengan variabel di `main`. Keduanya dua variabel berbeda dengan lingkup (*scope*) berbeda yang kebetulan bernama sama; hubungan di antara keduanya hanya berupa penyalinan nilai awal saat pemanggilan.

---

### 2.3 Percobaan 3 — Fungsi dengan Nilai Kembalian

**Langkah:** menambahkan `hitungTotalHarga22` (daftar harga disimpan dalam array), memodifikasi `main` agar membaca `pilihanMenu` dan `banyakItem` dengan `Scanner`, lalu menyimpan nilai kembalian ke `totalBayar`.

File final: `Week11/Cafe22.java`

```java
package Week11;

import java.util.Scanner;

public class Cafe22 {

    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga22(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu("Andi", true);

        System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
        int pilihanMenu = sc.nextInt();
        System.out.print("Masukkan jumlah item yang ingin dipesan: ");
        int banyakItem = sc.nextInt();

        int totalBayar = hitungTotalHarga22(pilihanMenu, banyakItem);

        System.out.println("Total harga untuk pesanan Anda: Rp" + totalBayar);
    }
}
```
![Output Percobaan 3 — menu 3 (Latte) sebanyak 2 porsi](images/Percobaan_2_3_Run.png)

*Output Percobaan 3 — menu 3 (Latte) sebanyak 2 porsi*

Pengecekan: Latte Rp22.000 × 2 = **Rp44.000** — sesuai dengan output.

#### Pertanyaan 1 — Tipe data, parameter, dan kapan butuh nilai kembalian

| Bagian | Tipe | Arti dalam program kafe |
|---|---|---|
| Nilai kembalian | `int` | total harga pesanan (dalam rupiah) |
| `pilihanMenu` | `int` | nomor menu yang dipilih (1–6), dipakai sebagai indeks `pilihanMenu - 1` pada array harga |
| `banyakItem` | `int` | jumlah porsi yang dipesan |

`Menu()` bertipe `void` karena tugasnya hanya **menampilkan** daftar menu dan tidak ada hasil yang perlu dikembalikan. Sebaliknya, `hitungTotalHarga22` bertipe `int` karena hasil hitungannya dibutuhkan pemanggil.

**Fungsi membutuhkan nilai kembalian** jika hasilnya akan dipakai lagi oleh pemanggil (disimpan ke variabel, dihitung diskonnya, dijumlahkan, dan sebagainya). **Tidak membutuhkannya** jika fungsi hanya melakukan aksi, seperti mencetak ke layar.

#### Pertanyaan 2 — Dua percobaan terkait `return`

| Percobaan | Hasil |
|---|---|
| (a) Memanggil `hitungTotalHarga22(...)` **tanpa** menyimpan ke `totalBayar` | **Tidak error** — program tetap berhasil dikompilasi dan dijalankan, tetapi nilai kembalian terbuang sehingga hasil hitungan tidak bisa dipakai lagi. |
| (b) Menghapus baris `return hargaTotal;` | **Error kompilasi** |

```text
Cafe22.java:29: error: missing return statement
    }
    ^
1 error
```

**Kesimpulan aturan `return`:** fungsi yang bertipe selain `void` **wajib** mengembalikan nilai yang sesuai tipenya pada setiap jalur eksekusi. Sebaliknya, pemanggil **tidak wajib** memakai nilai kembalian tersebut, walaupun mengabaikannya biasanya berarti hasil kerja fungsi sia-sia.

#### Pertanyaan 3 — Menu 7 dan menu 0

![Input menu 7 — ArrayIndexOutOfBoundsException (Index 6)](images/Percobaan_2_3_Soal3_menu7.png)

*Input menu 7 — ArrayIndexOutOfBoundsException (Index 6)*
![Input menu 0 — ArrayIndexOutOfBoundsException (Index -1)](images/Percobaan_2_3_Soal3_menu0.png)

*Input menu 0 — ArrayIndexOutOfBoundsException (Index -1)*

**Error:** `java.lang.ArrayIndexOutOfBoundsException`.

**Penyebab:** array `hargaItems` hanya memiliki 6 elemen dengan indeks valid **0–5**. Menu 7 membuat program mengakses `hargaItems[7 - 1]` = indeks **6**, sedangkan menu 0 mengakses `hargaItems[0 - 1]` = indeks **-1**. Keduanya di luar jangkauan array. Ini *runtime error*: kode lolos kompilasi karena compiler tidak mengetahui nilai input yang akan diketik pengguna.

**Modifikasi** (`Week11/Cafe22.java`): pesanan lebih dari satu jenis menu melalui perulangan, nomor menu di luar 1–6 ditolak dengan pesan *"Menu tidak tersedia"*, dan total keseluruhan ditampilkan di akhir.

```java
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu("Andi", true);

        int totalHarga = 0;
        String lagi;
        do {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                int banyakItem = sc.nextInt();
                totalHarga += hitungTotalHarga22(pilihanMenu, banyakItem);
            }

            System.out.print("Pesan menu lain? (y/n): ");
            lagi = sc.next();
        } while (lagi.equalsIgnoreCase("y"));

        System.out.println("\nTotal keseluruhan pesanan Anda: Rp" + totalHarga);
    }
```
![Pesan menu 1 (×2) dan 3 (×1), menu 7 dan 0 ditolak, lalu menu 6 (×1)](images/Percobaan_2_3_Soal3_Multi.png)

*Pesan menu 1 (×2) dan 3 (×1), menu 7 dan 0 ditolak, lalu menu 6 (×1)*

Perhitungan: 2 × 15.000 + 1 × 22.000 + 1 × 18.000 = **Rp70.000**. Menu 7 dan 0 ditolak tanpa membuat program berhenti.

#### Pertanyaan 4 — Fungsi `hitungDiskon`

File final: `Week11/Cafe22.java`

```java
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persen = 0;

        if (kodePromo.equals("DISKON50")) {
            persen = 50;
        } else if (kodePromo.equals("DISKON30")) {
            persen = 30;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persen += 10;
        }

        // kalikan dulu baru bagi, supaya hasil integer tidak terpotong menjadi 0
        return total * persen / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String namaPelanggan = sc.nextLine();
        System.out.print("Apakah pelanggan member? (y/n): ");
        boolean isMember = sc.next().equalsIgnoreCase("y");

        Menu(namaPelanggan, isMember);

        int totalHarga = 0;
        String lagi;
        do {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                int banyakItem = sc.nextInt();
                totalHarga += hitungTotalHarga22(pilihanMenu, banyakItem);
            }

            System.out.print("Pesan menu lain? (y/n): ");
            lagi = sc.next();
        } while (lagi.equalsIgnoreCase("y"));

        System.out.print("\nMasukkan kode promo: ");
        String kodePromo = sc.next();

        int diskon = hitungDiskon(totalHarga, kodePromo, isMember);
        int totalBayar = totalHarga - diskon;

        System.out.println("Total harga   : Rp" + totalHarga);
        System.out.println("Besar diskon  : Rp" + diskon);
        System.out.println("Total dibayar : Rp" + totalBayar);
    }
```
![Kode DISKON50 dan pelanggan member](images/Percobaan_2_3_Soal4_Valid.png)

*Kode DISKON50 dan pelanggan member*
![Kode promo tidak valid dan bukan member](images/Percobaan_2_3_Soal4_Invalid.png)

*Kode promo tidak valid dan bukan member*

| Skenario | Total | Diskon | Dibayar |
|---|---|---|---|
| `DISKON50` + member (50% + 10% = 60%) | Rp60.000 | Rp36.000 | **Rp24.000** |
| `HEMAT` (invalid) + bukan member | Rp40.000 | Rp0 | **Rp40.000** |

**Catatan operasi `int`:** rumus ditulis `total * persen / 100` (kalikan dulu, baru bagi). Jika ditulis `total * (persen / 100)`, maka `persen / 100` adalah pembagian bilangan bulat, misalnya `50 / 100 = 0`, sehingga diskon selalu 0. Diskon member 10% diasumsikan **ditambahkan** ke persentase promo (bukan diskon bertingkat).

---

### 2.4 Percobaan 4 — Fungsi Varargs

File final: `Week11/PengunjungCafe22.java`

```java
package Week11;

public class PengunjungCafe22 {

    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");
    }
}
```
![Output daftarPengunjung dengan 3, 1, dan 4 argumen](images/Percobaan_2_4_Run.png)

*Output daftarPengunjung dengan 3, 1, dan 4 argumen*

Blok pertama (Ali, Budi, Citra) adalah hasil langkah 4; blok kedua dan ketiga muncul setelah dua baris tambahan pada langkah 5–6. Jumlah nama yang tampil mengikuti jumlah argumen yang dikirim.

#### Pertanyaan 1 — Arti `String... namaPengunjung`

`String...` (*varargs*) berarti fungsi dapat menerima **nol, satu, atau banyak** argumen bertipe `String` sekaligus; jumlahnya bebas. Di dalam fungsi, semua argumen itu dikumpulkan dalam satu array `String[]`.

Pemanggilan `daftarPengunjung()` tanpa argumen **tidak error saat kompilasi maupun saat dijalankan**; program tetap berjalan dan hanya mencetak judul tanpa nama (panjang array = 0):

```java
package Week11;

public class PengunjungCafe22 {

    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static void main(String[] args) {
        // Soal 1: tanpa argumen
        daftarPengunjung();

        // Soal 2b: dikirim berupa array
        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);
    }
}
```
![Blok pertama: daftarPengunjung() tanpa argumen. Blok kedua: argumen berupa array](images/Percobaan_2_4_Soal1_2.png)

*Blok pertama: daftarPengunjung() tanpa argumen. Blok kedua: argumen berupa array*

#### Pertanyaan 2 — Varargs diperlakukan sebagai array

- **(a)** Fungsi diubah memakai perulangan *for-each* (`for (String nama : namaPengunjung)`) — dapat dilakukan karena `namaPengunjung` adalah array.
- **(b)** Memanggil `daftarPengunjung(tamu)` dengan `String[] tamu` **berhasil** dan menghasilkan output yang sama seperti `daftarPengunjung("Ali", "Budi", "Citra")`.

**Kesimpulan:** parameter *varargs* pada dasarnya adalah **array**. Compiler otomatis membungkus argumen-argumen yang dikirim ke dalam array, tetapi sebuah array jadi juga boleh dikirim langsung.

#### Pertanyaan 3 dan 4 — Varargs dengan parameter lain, dan `hitungTotalBelanja`

File final: `Week11/PengunjungCafe22.java`

```java
package Week11;

public class PengunjungCafe22 {

    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja nomor " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung(3, "Ali", "Budi", "Citra");
        daftarPengunjung(7, "Andi");

        System.out.println("\nTotal belanja (1 harga)  : Rp" + hitungTotalBelanja(15000));
        System.out.println("Total belanja (3 harga)  : Rp" + hitungTotalBelanja(15000, 20000, 22000));
        System.out.println("Total belanja (5 harga)  : Rp" + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
    }
}
```
![Output daftarPengunjung(int, String...) dan hitungTotalBelanja dengan 1, 3, dan 5 argumen](images/Percobaan_2_4_Soal3_4.png)

*Output daftarPengunjung(int, String...) dan hitungTotalBelanja dengan 1, 3, dan 5 argumen*

Hasil kompilasi dua bentuk deklarasi yang salah:

**(a)** `(String... namaPengunjung, int nomorMeja)`

```text
P.java:2: error: varargs parameter must be the last parameter
    static void daftarPengunjung(String... namaPengunjung, int nomorMeja) {
                                           ^
1 error
```
**(b)** `(String... namaPengunjung, int... nomorMeja)`

```text
P.java:2: error: varargs parameter must be the last parameter
    static void daftarPengunjung(String... namaPengunjung, int... nomorMeja) {
                                           ^
1 error
```

**Dua aturan penulisan parameter *varargs* di Java:**

1. Parameter *varargs* **harus berada di posisi paling akhir** dalam daftar parameter.
2. Dalam satu fungsi **hanya boleh ada satu** parameter *varargs*.

Hasil `hitungTotalBelanja`: 1 argumen = Rp15.000; 3 argumen = Rp57.000; 5 argumen = Rp79.000.

---

### 2.5 Percobaan 5 — Program dengan Fungsi versus Tanpa Fungsi

**Versi tanpa fungsi** — `Week11/HitungBalokTanpaFungsi22.java`

```java
package Week11;

import java.util.Scanner;

public class HitungBalok22 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = input.nextInt();

        System.out.println("Masukkan lebar");
        l = input.nextInt();

        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        L = p * l;
        System.out.println("Luas persegi panjang adalah " + L);
        vol = p * l * t;
        System.out.println("Volume balok adalah " + vol);

        input.close();
    }
}
```
![Output versi tanpa fungsi (panjang 4, lebar 3, tinggi 5)](images/Percobaan_2_5_TanpaFungsi.png)

*Output versi tanpa fungsi (panjang 4, lebar 3, tinggi 5)*
**Versi dengan fungsi** — `Week11/HitungBalok22.java`

```java
package Week11;

import java.util.Scanner;

public class HitungBalok22 {

    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int p, l, t, L, vol;

        System.out.println("Masukkan panjang");
        p = input.nextInt();

        System.out.println("Masukkan lebar");
        l = input.nextInt();

        System.out.println("Masukkan tinggi");
        t = input.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas Persegi Panjang adalah " + L);

        vol = hitungVolume(t, p, l);
        System.out.println("Volume Balok adalah " + vol);
        input.close();
    }
}
```
![Output versi dengan fungsi (panjang 4, lebar 3, tinggi 5)](images/Percobaan_2_5_DenganFungsi.png)

*Output versi dengan fungsi (panjang 4, lebar 3, tinggi 5)*

#### Pertanyaan 1 — Apakah outputnya sama? Urutan eksekusi versi dengan fungsi

**Ya, nilainya sama:** luas persegi panjang = **12** dan volume balok = **60** (perbedaan hanya pada huruf besar/kecil teks label, sesuai kode jobsheet).

Urutan eksekusi versi dengan fungsi:

1. Program dijalankan, JVM memulai dari `main`.
2. `Scanner` dibuat dan variabel `p, l, t, L, vol` dideklarasikan.
3. Pengguna memasukkan `p = 4`, `l = 3`, `t = 5`.
4. `L = hitungLuas(p, l)` → kendali pindah ke `hitungLuas(4, 3)`: `pjg = 4`, `lb = 3`, `Luas = 12`, dikembalikan ke `main` → `L = 12`, lalu dicetak.
5. `vol = hitungVolume(t, p, l)` → kendali pindah ke `hitungVolume(5, 4, 3)` (`tinggi = 5`, `a = 4`, `b = 3`).
6. Di dalam `hitungVolume`, ada pemanggilan `hitungLuas(a, b)` = `hitungLuas(4, 3)` → mengembalikan 12 ke `hitungVolume`.
7. `hitungVolume` menghitung `12 * 5 = 60` dan mengembalikan 60 ke `main` → `vol = 60`, lalu dicetak.
8. `input.close()` dijalankan dan `main` selesai, program berhenti.

#### Pertanyaan 2 — Program `LacakFungsi`

File final: `Week11/LacakFungsi22.java`

```java
package Week11;

public class LacakFungsi {
    static int kali2(int x) {
        return x * 2;
    }

    static int tambah(int a, int b) {
        return a + b;
    }

    static void cetak(int n) {
        for (int i = n; i > 0; i -= 2) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int a = kali2(3);
        int b = tambah(a, kali2(1));
        cetak(b);
        cetak(tambah(b, -a) + 1);
    }
}
```
![Output LacakFungsi — sama dengan tebakan manual](images/Percobaan_2_5_Soal2.png)

*Output LacakFungsi — sama dengan tebakan manual*

**Output (hasil tebakan dan hasil eksekusi sama):**

```text
8 6 4 2 
3 1 
```

**Urutan pemanggilan baris 18–21:**

| Baris | Proses | Hasil |
|---|---|---|
| 18 `int a = kali2(3);` | `kali2(3)` → `3 * 2` | `a = 6` |
| 19 `int b = tambah(a, kali2(1));` | argumen `kali2(1)` dievaluasi lebih dulu = 2, lalu `tambah(6, 2)` | `b = 8` |
| 20 `cetak(b);` | `cetak(8)`: `i` = 8, 6, 4, 2 (turun 2 selama `i > 0`) | mencetak `8 6 4 2 ` |
| 21 `cetak(tambah(b, -a) + 1);` | dari dalam ke luar: `tambah(8, -6)` = 2, ditambah 1 = 3, lalu `cetak(3)`: `i` = 3, 1 | mencetak `3 1 ` |

#### Pertanyaan 3 — Urutan argumen tertukar

Pemanggilan `hitungVolume(p, l, t)` memberi `tinggi = 4`, `a = 3`, `b = 5` → `hitungLuas(3, 5) * 4 = 60`. Pemanggilan semula `hitungVolume(t, p, l)` → `hitungLuas(4, 3) * 5 = 60`. **Hasilnya tidak berbeda**, karena volume adalah perkalian tiga sisi yang bersifat komutatif. Itu hanya kebetulan: secara makna, nilai panjang masuk ke parameter `tinggi`.

Contoh fungsi yang hasilnya **salah** jika argumen tertukar:

```java
static int selisih(int besar, int kecil) { return besar - kecil; }
// selisih(10, 4) = 6   |   selisih(4, 10) = -6
```

**Compiler tidak dapat mendeteksi** kesalahan ini: kedua argumen bertipe `int`, sehingga tipenya cocok dan kompilasi sukses. Kesalahan ini berupa *logic error* yang baru terlihat dari hasil yang salah. Sebaliknya, `Menu(true, "Andi")` pada Percobaan 2 **ditolak** compiler karena tipenya tidak cocok (`boolean` ke `String`). Compiler hanya memeriksa **tipe**, bukan **makna** tiap argumen — karena itu nama parameter yang jelas dan urutan yang konsisten penting.

#### Pertanyaan 4 — `hitungLuasPermukaanBalok`

File final: `Week11/HitungBalok22.java`

```java
    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.println("=== Balok ke-" + i + " ===");

            System.out.println("Masukkan panjang");
            int p = input.nextInt();
            System.out.println("Masukkan lebar");
            int l = input.nextInt();
            System.out.println("Masukkan tinggi");
            int t = input.nextInt();

            System.out.println("Luas permukaan balok adalah " + hitungLuasPermukaanBalok(p, l, t));
            System.out.println("Volume balok adalah " + hitungVolume(t, p, l));
        }
        input.close();
    }
```
![Luas permukaan dan volume untuk 3 balok berbeda](images/Percobaan_2_5_Soal4.png)

*Luas permukaan dan volume untuk 3 balok berbeda*

| Balok | p × l × t | Luas permukaan | Volume |
|---|---|---|---|
| 1 | 4 × 3 × 5 | 94 | 60 |
| 2 | 6 × 2 × 7 | 136 | 84 |
| 3 | 10 × 5 × 3 | 190 | 150 |

**Perbandingan:** versi **dengan fungsi** lebih ringkas dan lebih mudah diperbaiki. Rumus luas permukaan dan volume ditulis **satu kali** dalam fungsinya, lalu dipakai untuk balok mana pun. Jika rumus salah, perbaikan cukup di **satu tempat**. Pada versi tanpa fungsi, rumus yang sama tertanam langsung di `main` dan harus disalin untuk tiap balok (atau tiap bagian program yang membutuhkannya), sehingga kodenya lebih panjang dan perbaikan harus dilakukan di banyak tempat; satu salinan yang terlewat menghasilkan hasil yang tidak konsisten. Fungsi juga memberi nama yang bermakna pada setiap perhitungan dan dapat dipakai ulang oleh bagian program lain.

---

## 3. Tugas

### Tugas 1 — Bangun Ruang (nomor absen 22 = genap → `KubusLimas22`)

File final: `Week11/KubusLimas22.java`

```java
package Week11;

import java.util.Scanner;

public class KubusLimas22 {

    static int luasPersegi(int s) {
        return s * s;
    }

    static int volumeKubus(int s) {
        return s * s * s;
    }

    static int luasPermukaanKubus(int s) {
        return 6 * luasPersegi(s);
    }

    static double volumeLimasPersegi(int s, int t) {
        // dibagi 3.0 (bukan 3) agar hasil tidak terpotong menjadi bilangan bulat
        return luasPersegi(s) * t / 3.0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;
        int s, t;

        do {
            System.out.println("===== MENU BANGUN RUANG =====");
            System.out.println("1. Luas Persegi");
            System.out.println("2. Volume Kubus");
            System.out.println("3. Luas Permukaan Kubus");
            System.out.println("4. Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan sisi persegi: ");
                    s = sc.nextInt();
                    System.out.println("Luas persegi = " + luasPersegi(s));
                    break;
                case 2:
                    System.out.print("Masukkan sisi kubus: ");
                    s = sc.nextInt();
                    System.out.println("Volume kubus = " + volumeKubus(s));
                    break;
                case 3:
                    System.out.print("Masukkan sisi kubus: ");
                    s = sc.nextInt();
                    System.out.println("Luas permukaan kubus = " + luasPermukaanKubus(s));
                    break;
                case 4:
                    System.out.print("Masukkan sisi alas: ");
                    s = sc.nextInt();
                    System.out.print("Masukkan tinggi limas: ");
                    t = sc.nextInt();
                    System.out.println("Volume limas persegi = " + volumeLimasPersegi(s, t));
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }

            if (pilihan != 0) {
                System.out.println();
            }
        } while (pilihan != 0);

        sc.close();
    }
}
```
![Menu perhitungan berulang sampai pengguna memilih 0](images/Tugas_1_KubusLimas.png)

*Menu perhitungan berulang sampai pengguna memilih 0*

- `luasPermukaanKubus` memanggil `luasPersegi` (6 × luas sisi).
- `volumeLimasPersegi` memanggil `luasPersegi` dan dibagi **3.0** (bukan `3`) agar hasil tidak terpotong: untuk sisi 4 dan tinggi 5, `16 * 5 / 3.0 = 26.666666666666668`, sedangkan `16 * 5 / 3` (pembagian `int`) hanya menghasilkan `26`.
- `main` menampilkan menu berulang (`do-while`), membaca input sesuai pilihan, dan berhenti saat pengguna memilih **0**.

### Tugas 2 — Bank Sampah

File final: `Week11/BankSampah22.java`

```java
package Week11;

import java.util.Locale;
import java.util.Scanner;

public class BankSampah22 {

    // Locale.US supaya titik desimal (12.5) konsisten di semua komputer
    static Scanner sc = new Scanner(System.in).useLocale(Locale.US);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah " + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n--- Data Setoran ---");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf(Locale.US, "Nasabah %d : %.2f kg%n", i + 1, setoran[i]);
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(n);
        tampilSetoran(setoran);
        System.out.printf(Locale.US, "Total setoran : %.2f kg%n", totalSetoran(setoran));

        System.out.println("\n--- Saldo Nasabah (Rp3000/kg) ---");
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], 3000);
            System.out.printf(Locale.US, "Nasabah %d : Rp%.0f%n", i + 1, saldo);
        }

        int idx = nasabahTerbanyak(setoran);
        System.out.printf(Locale.US, "\nSetoran terbanyak : Nasabah %d (%.2f kg)%n", idx + 1, setoran[idx]);
    }
}
```
![Output BankSampah22 dengan 4 nasabah](images/Tugas_2_BankSampah.png)

*Output BankSampah22 dengan 4 nasabah*

Total setoran 12,5 + 8 + 20,25 + 15 = **55,75 kg**; nasabah dengan setoran terbanyak adalah **nasabah 3** (20,25 kg). `Scanner` memakai `Locale.US` agar desimal ditulis dengan titik (`12.5`) di semua komputer.

### Tugas 3 — Rekap Laundry Pak Rudi

#### 3(a) Data tetap dari tabel

File final: `Week11/RekapLaundry22.java`

```java
package Week11;

import java.util.Scanner;

public class RekapLaundry22 {

    static Scanner sc = new Scanner(System.in);

    static void inputData(int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat " + layanan[i] + " hari " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static int totalPerHari(int[][] data, int idxHari) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i][idxHari];
        }
        return total;
    }

    static void layananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan total cucian tertinggi: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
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

    static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== Pendapatan per Layanan ===");
        int totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.printf("%-14s : Rp%d%n", layanan[i], pendapatan);
            totalPendapatan += pendapatan;
        }
        System.out.println("Total pendapatan  : Rp" + totalPendapatan);
    }

    static void tampilData(int[][] data, String[] layanan, String[] hari) {
        System.out.println("\n=== Rekap Berat Cucian (kg) ===");
        System.out.printf("%-14s", "Layanan");
        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%-10s", hari[j]);
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s", layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static void tampilTotalDanRekap(int[][] data, String[] layanan, String[] hari, int[] harga) {
        System.out.println("\n=== Total per Layanan ===");
        for (int i = 0; i < data.length; i++) {
            System.out.println(layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }
        layananTertinggi(data, layanan);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari] + " (" + totalPerHari(data, idxHari) + " kg)");

        hitungPendapatan(data, layanan, harga);
    }

    public static void main(String[] args) {
        String[] layanan = {"Cuci Kering", "Cuci Setrika", "Setrika Saja", "Express"};
        int[] harga = {6000, 8000, 5000, 12000};
        String[] hari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int[][] data = new int[layanan.length][hari.length];

        inputData(data, layanan, hari);
        tampilData(data, layanan, hari);
        tampilTotalDanRekap(data, layanan, hari, harga);
    }
}
```
![Output RekapLaundry22 (data dari tabel soal)](images/Tugas_3a_RekapLaundry.png)

*Output RekapLaundry22 (data dari tabel soal)*

| Hasil | Nilai |
|---|---|
| Total Cuci Kering / Cuci Setrika / Setrika Saja / Express | 100 / 140 / 48 / 34 kg |
| Layanan tertinggi | Cuci Setrika (140 kg) |
| Hari tersibuk | Sabtu (82 kg) |
| Total pendapatan | Rp2.368.000 |

#### 3(b) Jumlah layanan dan hari dari input pengguna

File final: `Week11/RekapLaundry22.java`

Ukuran array dibuat dari input (`new String[jumlahLayanan]`, `new int[jumlahLayanan][jumlahHari]`), dan semua fungsi memakai `data.length` / `data[i].length` sehingga tetap benar untuk ukuran berapa pun. Hari ditampilkan sebagai *Hari ke-1*, *Hari ke-2*, dan seterusnya.

```java
package Week11;

import java.util.Scanner;

public class RekapLaundry22 {

    static Scanner sc = new Scanner(System.in);

    static int bacaInt(String pesan) {
        System.out.print(pesan);
        return Integer.parseInt(sc.nextLine().trim());
    }

    static String bacaString(String pesan) {
        System.out.print(pesan);
        return sc.nextLine();
    }

    static void inputData(int[][] data, String[] layanan, String[] hari) {
        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                data[i][j] = bacaInt("Berat " + layanan[i] + " " + hari[j] + " (kg): ");
            }
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static int totalPerHari(int[][] data, int idxHari) {
        int total = 0;
        for (int i = 0; i < data.length; i++) {
            total += data[i][idxHari];
        }
        return total;
    }

    static void layananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan total cucian tertinggi: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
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

    static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        System.out.println("\n=== Pendapatan per Layanan ===");
        int totalPendapatan = 0;
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.printf("%-14s : Rp%d%n", layanan[i], pendapatan);
            totalPendapatan += pendapatan;
        }
        System.out.println("Total pendapatan  : Rp" + totalPendapatan);
    }

    static void tampilData(int[][] data, String[] layanan, String[] hari) {
        System.out.println("\n=== Rekap Berat Cucian (kg) ===");
        System.out.printf("%-14s", "Layanan");
        for (int j = 0; j < hari.length; j++) {
            System.out.printf("%-10s", hari[j]);
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-14s", layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%-10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static void tampilTotalDanRekap(int[][] data, String[] layanan, String[] hari, int[] harga) {
        System.out.println("\n=== Total per Layanan ===");
        for (int i = 0; i < data.length; i++) {
            System.out.println(layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }
        layananTertinggi(data, layanan);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxHari] + " (" + totalPerHari(data, idxHari) + " kg)");

        hitungPendapatan(data, layanan, harga);
    }

    public static void main(String[] args) {
        int jumlahLayanan = bacaInt("Masukkan jumlah layanan: ");
        int jumlahHari = bacaInt("Masukkan jumlah hari: ");

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        for (int i = 0; i < jumlahLayanan; i++) {
            layanan[i] = bacaString("Nama layanan ke-" + (i + 1) + ": ");
            harga[i] = bacaInt("Harga per kg " + layanan[i] + ": ");
        }

        String[] hari = new String[jumlahHari];
        for (int j = 0; j < jumlahHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }

        int[][] data = new int[jumlahLayanan][jumlahHari];
        System.out.println();
        inputData(data, layanan, hari);
        tampilData(data, layanan, hari);
        tampilTotalDanRekap(data, layanan, hari, harga);
    }
}
```
![Pengujian: 3 layanan dan 4 hari](images/Tugas_3b_RekapLaundry.png)

*Pengujian: 3 layanan dan 4 hari*

---

## 4. Kesimpulan

1. Fungsi *static* memecah program menjadi bagian kecil yang dapat dipanggil berulang sehingga kode lebih ringkas, mudah dibaca, dan mudah diperbaiki.
2. **Parameter** menerima nilai dari **argumen** yang dikirim saat pemanggilan; jumlah, urutan, dan tipenya harus sesuai. Perubahan pada parameter tidak memengaruhi variabel asal di pemanggil (*pass by value*).
3. Fungsi bertipe selain `void` **wajib** memakai `return` dengan tipe yang sesuai; fungsi `void` hanya menjalankan aksi.
4. *Varargs* (`tipe...`) menerima jumlah argumen bebas dan diperlakukan sebagai array; harus menjadi parameter terakhir dan hanya boleh satu per fungsi.
5. Urutan penulisan fungsi tidak memengaruhi urutan eksekusi; eksekusi selalu dimulai dari `main` dan mengikuti alur pemanggilan.