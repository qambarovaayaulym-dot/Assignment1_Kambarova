import java.util.Scanner;
public class task3 {
    static int c1 = 0, c2 = 0;

    static long slow(long a, int n, int m) {
        c1++;
        if (n == 0) return 1 % m;
        return a * slow(a, n - 1, m) % m;
    }

    static long fast(long a, int n, int m) {
        c2++;
        if (n == 0) return 1 % m;
        long x = fast(a, n / 2, m);
        if (n % 2 == 0) return x * x % m;
        return (x * x % m) * a % m;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int n = sc.nextInt();
        int m = sc.nextInt();

        if (n < 0 || m <= 0 || a < 0) {
            System.out.println("Invalid input");
            return;
        }

        System.out.println("Slow: " + slow(a, n, m));
        System.out.println("Calls: " + c1);
        System.out.println("Fast: " + fast(a, n, m));
        System.out.println("Calls: " + c2);
    }
}
