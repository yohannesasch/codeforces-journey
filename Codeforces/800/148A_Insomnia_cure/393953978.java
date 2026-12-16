// Codeforces: https://codeforces.com/contest/148/A
// Problem: Insomnia cure
// Submission: https://codeforces.com/contest/148/submission/393953978
// Language: Java 21
// Submitted: 2026-10-10T12:36:49.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int k = in.nextInt();
        int l = in.nextInt();
        int m = in.nextInt();
        int n = in.nextInt();
        int d = in.nextInt();

        int counter = 0;

        for (int i = 1; i <= d; i++) {

            if (i % k == 0 || i % l == 0 || i % m == 0 || i % n == 0) {
                counter++;
            }
        }

        System.out.println(counter);

        in.close();
    }
}
