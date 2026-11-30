import java.util.Scanner;

public class Day90 {
    static void sapa(String nama) {
        System.out.println("Halo, " + nama + "!");
    }

    static void hitung(int a, int b) {
        int c = a + b;
        System.out.println("Hasil " + a + " + " + b + " = " + c);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        sapa("Java");

        System.out.print("Masukkan angka pertama: ");
        int a = input.nextInt();
        System.out.print("Masukkan angka kedua: ");
        int b = input.nextInt();

        hitung(a, b);

        input.close();
    }
}