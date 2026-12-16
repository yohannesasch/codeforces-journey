// Codeforces: https://codeforces.com/contest/1791/A
// Problem: Codeforces Checking
// Submission: https://codeforces.com/contest/1791/submission/401288854
// Language: Java 21
// Submitted: 2026-12-08T10:05:52.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        String cf = "codeforces";

        int n = in.nextInt();

        for (int i = 0; i < n; i++) {

            char letter = in.next().charAt(0);

            if (cf.contains(String.valueOf(letter))) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}
