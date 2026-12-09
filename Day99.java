import java.util.Scanner;

public class Day99 {
    static boolean prima(int x) {
        if (x < 2) {
            return false;
        }
        for (int i = 2; i < x; i++) {
            if (x % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();

        for (int i = 1; i <= a; i++) {
            if (prima(i)) {
                System.out.print(i + " ");
            }
        }

        input.close();
    }
}