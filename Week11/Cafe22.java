package Week11;

import java.util.Locale;
import java.util.Scanner;

public class Cafe22 {

    // Daftar harga menu (urutan sama dengan nomor menu 1 - 6)
    static final int[] HARGA_ITEMS = {15000, 20000, 22000, 12000, 10000, 18000};

    // Percobaan 1 + 2: fungsi Menu dengan parameter
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }

        System.out.println("======= MENU RESTO KAFE =======");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==============================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    // Percobaan 3: fungsi dengan nilai kembalian
    public static int hitungTotalHarga22(int pilihanMenu, int banyakItem) {
        int hargaTotal = HARGA_ITEMS[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    // Percobaan 3 no.4: mengembalikan nominal diskon
    // Kalikan dulu baru bagi 100 supaya hasil int tidak terpotong.
    // Diskon member (10%) ditambahkan ke persen diskon promo.
    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persen = 0;

        if (kodePromo.equalsIgnoreCase("DISKON50")) {
            persen = 50;
        } else if (kodePromo.equalsIgnoreCase("DISKON30")) {
            persen = 30;
        } else if (!kodePromo.isEmpty()) {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persen += 10;
        }

        return total * persen / 100;
    }

    static String rupiah(int nilai) {
        return String.format(Locale.US, "Rp %,d", nilai);
    }

    // Membaca bilangan bulat dari keyboard (mengulang jika input salah)
    static int bacaInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa bilangan bulat.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nama pelanggan: ");
        String nama = sc.nextLine();
        System.out.print("Member? (y/n): ");
        boolean isMember = sc.nextLine().trim().equalsIgnoreCase("y");
        int jamKunjung = bacaInt(sc, "Jam kunjung (0-23): ");

        System.out.println();
        Menu(nama, isMember, jamKunjung);

        // Pesan lebih dari satu jenis menu, berhenti jika memilih 0
        int totalHarga = 0;
        while (true) {
            int pilihanMenu = bacaInt(sc, "\nMasukkan nomor menu yang ingin Anda pesan (0 untuk selesai): ");

            if (pilihanMenu == 0) {
                break;
            }
            if (pilihanMenu < 1 || pilihanMenu > HARGA_ITEMS.length) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            int banyakItem = bacaInt(sc, "Masukkan jumlah item yang ingin dipesan: ");
            if (banyakItem <= 0) {
                System.out.println("Jumlah item harus lebih dari 0");
                continue;
            }

            int totalBayar = hitungTotalHarga22(pilihanMenu, banyakItem);
            totalHarga += totalBayar;
            System.out.println("Subtotal menu " + pilihanMenu + ": " + rupiah(totalBayar));
        }

        if (totalHarga == 0) {
            System.out.println("Tidak ada pesanan.");
            sc.close();
            return;
        }

        System.out.print("Masukkan kode promo (kosongkan jika tidak ada): ");
        String kodePromo = sc.nextLine().trim();

        int diskon = hitungDiskon(totalHarga, kodePromo, isMember);
        int harusDibayar = totalHarga - diskon;

        System.out.println("\n===== RINGKASAN PESANAN =====");
        System.out.println("Total harga       : " + rupiah(totalHarga));
        System.out.println("Diskon            : " + rupiah(diskon));
        System.out.println("Total yang dibayar: " + rupiah(harusDibayar));

        sc.close();
    }
}
