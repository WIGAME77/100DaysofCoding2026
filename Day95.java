import java.util.Scanner;

public class Day95 {
    static int tambah(int a, int b) {
        return a + b;
    }

    static int kurang(int a, int b) {
        return a - b;
    }

    static int kali(int a, int b) {
        return a * b;
    }

    static double bagi(double a, double b) {
        return a / b;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("angka pertama: ");
        int a = input.nextInt();
        System.out.print("angka kedua: ");
        int b = input.nextInt();

        System.out.println("Penjumlahan : " + tambah(a, b));
        System.out.println("Pengurangan : " + kurang(a, b));
        System.out.println("Perkalian   : " + kali(a, b));
        System.out.println("Pembagian   : " + bagi(a, b));

        input.close();
    }
}