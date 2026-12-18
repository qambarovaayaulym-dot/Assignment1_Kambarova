import java.util.Scanner;
public class task4 {
    static int calls = 0;

    static long g(int p, int q, int n) {
        calls++;
        if (n == 0) return p;
        if (n == 1) return q;
        return g(p, q, n - 1) + g(p, q, n - 2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p = sc.nextInt();
        int q = sc.nextInt();
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid input");
            return;
        }

        System.out.println("Result: " + g(p, q, n));
        System.out.println("Calls: " + calls);
    }
}