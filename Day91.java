import java.util.Scanner;

public class Day91 {
    static void cek(int a) {
        if (a < 0) {
            System.out.println("Angka negatif, proses dihentikan.");
            return;
        }
        System.out.println("Angka valid: " + a);
    }

    static int kali(int a, int b) {
        int c = a * b;
        return c;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int a = input.nextInt();
        cek(a);

        System.out.print("Masukkan angka kedua: ");
        int b = input.nextInt();

        int hasil = kali(a, b);
        System.out.println("Hasil perkalian: " + hasil);

        input.close();
    }
}