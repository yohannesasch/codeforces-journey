// Codeforces: https://codeforces.com/contest/617/A
// Problem: Elephant
// Submission: https://codeforces.com/contest/617/submission/385402861
// Language: Java 21
// Submitted: 2026-08-03T12:31:34.000Z
// Rating: 800
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int f = in.nextInt();

        if (f % 5 == 0) {
            System.out.println(f/5);
        } else {
            int n = f % 5;
            System.out.println((f-n)/5 + 1);
        }
    }
}
