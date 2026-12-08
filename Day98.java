import java.util.Scanner;

public class Day98 {
    static int fibo(int a) {
        if (a <= 1) {
            return a;
        }
        return fibo(a - 1) + fibo(a - 2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();

        System.out.println("Deretan Fibonacci:");
        for (int i = 1; i <= a; i++) {
            System.out.print(fibo(i) + " ");
        }

        input.close();
    }
}