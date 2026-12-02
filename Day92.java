import java.util.Scanner;

public class Day92 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double a = input.nextDouble();

        System.out.println("Math.ceil  (bulat ke atas)    : " + Math.ceil(a));
        System.out.println("Math.floor (bulat ke bawah)   : " + Math.floor(a));
        System.out.println("Math.round (bulat terdekat)   : " + Math.round(a));

        input.close();
    }
}