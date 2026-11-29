public class Day89 {
    static String teks() {
        return "Method Non-Void";
    }

    static int hitung() {
        int a = 77;
        int b = 46;
        int c = a * b;
        return c;
    }

    public static void main(String[] args) {
        System.out.println(teks());

        int hasil = hitung();
        System.out.println("Hasil perkalian: " + hasil);
    }
}