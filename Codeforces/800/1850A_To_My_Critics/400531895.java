// Codeforces: https://codeforces.com/contest/1850/A
// Problem: To My Critics
// Submission: https://codeforces.com/contest/1850/submission/400531895
// Language: Java 21
// Submitted: 2026-12-01T14:47:27.000Z
// Rating: 800
import java.util.Scanner;

public class Main {

    public static void solution(Scanner in) {

            int a = in.nextInt();
            int b = in.nextInt();
            int c = in.nextInt();

            if ( a + b >= 10 || b + c >= 10 || a + c >= 10 ) {
                System.out.println("YES");
            } else {
                System.out.println("NO");

            }


    }
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        for (int i = 0; i < n; i++) {
            solution(in);
        }

        in.close();

    }
}
