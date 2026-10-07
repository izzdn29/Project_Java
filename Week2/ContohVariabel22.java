package Week2;

public class ContohVariabel22 {

    public static void main(String[] args) {
        System.out.println("Hello, world!");

        String salahSatuHobySayaAdalah = "Bermain Petak Umpet";
        boolean isPandai = true;
        char jenisKelamin = 'L';
        byte umurSayaSekarang = 20;
        double ipk = 3.50, tinggi = 1.78;
        System.out.println("Hoby saya: " + salahSatuHobySayaAdalah);
        System.out.println("Apakah saya pandai? " + isPandai);
        System.out.println("Jenis kelamin: " + jenisKelamin);
        System.out.println("Umur saat ini: " + umurSayaSekarang);
        System.out.println(String.format("Saya beripk %s, dengan tinggi badan %s", ipk, tinggi));

    }
}