public class Kalkulator {

    public static void hitungPenjumlahan(int a, int b) {
        int hasil = a + b;
        System.out.println("Penjumlahan : " + hasil);
    }

    public static void hitungPengurangan(int a, int b) {
        int hasil = a - b;
        System.out.println("Pengurangan : " + hasil);
    }

    public void hitungPerkalian(int a, int b) {
        int hasil = a * b;
        System.out.println("Perkalian : " + hasil);
    }

    public void hitungPembagian(double a, double b) {
        if (b == 0) {
            System.out.println("Tidak bisa dibagi nol");
        } else {
            double hasil = a / b;
            System.out.println("Pembagian : " + hasil);
        }
    }

    public void sederhana(int pembilang, int penyebut) {
        if (penyebut == 0) {
            System.out.println("Penyebut tidak boleh nol");
            return;
        }

        int fpb = cariFPB(pembilang, penyebut);

        pembilang /= fpb;
        penyebut /= fpb;

        System.out.println("Hasil sederhana : " + pembilang + "/" + penyebut);
    }

    private int cariFPB(int a, int b) {
        while (b != 0) {
            int sisa = a % b;
            a = b;
            b = sisa;
        }
        return a;
    }
}
