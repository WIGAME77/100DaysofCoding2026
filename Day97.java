import java.util.Scanner;

public class Day97 {
    static int faktorial(int a) {
        if (a <= 1) {
            return 1;
        }
        return a * faktorial(a - 1);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a = input.nextInt();

        int b = faktorial(a);
        System.out.println("Faktorial dari " + a + " adalah: " + b);

        input.close();
    }
}