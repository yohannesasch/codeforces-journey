// Codeforces: https://codeforces.com/contest/231/A
// Problem: Team
// Submission: https://codeforces.com/contest/231/submission/381866692
// Language: Java 21
// Submitted: 2026-07-09T14:30:58.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int solved = 0;

        for (int i = 0; i < n; i++) {
            int a = in.nextInt();
            int b = in.nextInt();
            int c = in.nextInt();

            if (a + b + c >= 2) {
                solved++;
            }
        }

        System.out.println(solved);
    }
}
