// Codeforces: https://codeforces.com/contest/1896/B
// Problem: AB Flipping
// Submission: https://codeforces.com/contest/1896/submission/402362859
// Language: Java 21
// Submitted: 2026-12-15T17:08:25.000Z
// Rating: 900
import java.util.Scanner;

public class BAbFlipping {

    public static void solution(Scanner in) {
        int n = in.nextInt();

        String s = in.next();

        int a = s.indexOf("A");
        int b = s.lastIndexOf("B");

        if (a == -1 || b == -1) {
            System.out.println(0);
        } else {
            System.out.println(Math.max(0, b - a));

        }



    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int tests = in.nextInt();

        for (int i = 0; i < tests; i++) {
            solution(in);
        }
    }
}
