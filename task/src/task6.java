import java.util.Scanner;

public class task6 {

    static void reverseStrings(Scanner sc, int n) {
        if (n == 0) return;
        String s = sc.next();
        reverseStrings(sc, n - 1);
        System.out.println(s);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        reverseStrings(sc, n);
        sc.close();
    }
}