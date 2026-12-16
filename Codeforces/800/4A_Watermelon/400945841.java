// Codeforces: https://codeforces.com/contest/4/A
// Problem: Watermelon
// Submission: https://codeforces.com/contest/4/submission/400945841
// Language: Java 21
// Submitted: 2026-12-05T11:53:13.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        if (n == 0 || n == 2) {
            System.out.println("NO");
            return;
        }

        if (n % 2  == 0) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }


    }
}
