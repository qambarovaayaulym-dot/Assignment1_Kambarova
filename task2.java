import java.util.Scanner;
public class task2 {
    static int calls = 0;

    static int max(int[] a, int n) {
        calls++;
        if (n == 1) return a[0];
        return Math.max(a[n - 1], max(a, n - 1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input");
            return;
        }

        int[] a = new int[n];
        for (int i = 0; i < n; i++)
            a[i] = sc.nextInt();

        System.out.println("Max: " + max(a, n));
        System.out.println("Calls: " + calls);
    }
}