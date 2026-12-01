package Week11;

public class PengunjungCafe22 {

    // Varargs: boleh dikirim 0, 1, atau banyak argumen String
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        if (namaPengunjung.length == 0) {
            System.out.println("(tidak ada pengunjung)");
        }
        for (String nama : namaPengunjung) { // for-each: bukti varargs = array
            System.out.println("- " + nama);
        }
    }

    // Varargs harus parameter TERAKHIR dan hanya boleh ada SATU per fungsi
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Meja nomor " + nomorMeja);
        daftarPengunjung(namaPengunjung); // array diteruskan sebagai varargs
    }

    // Bentuk di bawah ini TIDAK bisa dikompilasi:
    // static void daftarPengunjung(String... namaPengunjung, int nomorMeja) { }       // varargs bukan yang terakhir
    // static void daftarPengunjung(String... namaPengunjung, int... nomorMeja) { }    // dua varargs

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");

        System.out.println();
        daftarPengunjung(); // tanpa argumen: tetap jalan, array kosong

        System.out.println();
        String[] tamu = {"Ali", "Budi", "Citra"}; // array langsung dikirim
        daftarPengunjung(tamu);

        System.out.println();
        daftarPengunjung(5, "Hana", "Indra");

        System.out.println();
        System.out.println("Total belanja (1 argumen) : " + hitungTotalBelanja(15000));
        System.out.println("Total belanja (3 argumen) : " + hitungTotalBelanja(15000, 20000, 22000));
        System.out.println("Total belanja (5 argumen) : " + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
    }
}
