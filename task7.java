import java.util.Scanner;

public class task7 {
    static int calls = 0;

    static void subsets(int n, int k, int i, String s) {
        calls++;

        if (k == 0) {
            System.out.println(s);
            return;
        }

        if (n - i + 1 < k) return;

        subsets(n, k - 1, i + 1, s + i + " ");
        subsets(n, k, i + 1, s);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        if (n < 0 || k < 0 || k > n) {
            System.out.println("Invalid input");
            return;
        }

        subsets(n, k, 1, "");
        System.out.println("Calls: " + calls);
    }
}