import java.util.Scanner;

public class Day96 {
    static int luas(int a) {
        return a * a;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a = input.nextInt();

        int b = luas(a);
        System.out.println("Luas persegi: " + b);

        input.close();
    }
}