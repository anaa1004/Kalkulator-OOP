import java.util.Scanner;

public class MainKalkulator {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        // STATIC
        System.out.print("Masukkan nilai 1: ");
        int a = in.nextInt();
        System.out.print("Masukkan nilai 2: ");
        int b = in.nextInt();

        Kalkulator.hitungPenjumlahan(a, b);
        Kalkulator.hitungPengurangan(a, b);

        // NON STATIC
        Kalkulator k = new Kalkulator();

        System.out.print("Masukkan nilai 1: ");
        int c = in.nextInt();
        System.out.print("Masukkan nilai 2: ");
        int d = in.nextInt();

        k.hitungPerkalian(c, d);
        k.hitungPembagian(c, d);

        // Sederhanakan Pecahan
        System.out.print("Masukkan pembilang: ");
        int p = in.nextInt();
        System.out.print("Masukkan penyebut: ");
        int q = in.nextInt();

        k.sederhana(p, q);
    }
}
