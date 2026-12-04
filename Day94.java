import java.util.Scanner;

public class Day94 {
    static void cetak(String a, int b) {
        for (int i = 1; i <= b; i++) {
            System.out.println(i + ". " + a);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan teks: ");
        String a = input.nextLine();
        System.out.print("Masukkan jumlah cetak: ");
        int b = input.nextInt();

        cetak(a, b);

        input.close();
    }
}