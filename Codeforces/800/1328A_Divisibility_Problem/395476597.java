// Codeforces: https://codeforces.com/contest/1328/A
// Problem: Divisibility Problem
// Submission: https://codeforces.com/contest/1328/submission/395476597
// Language: Java 21
// Submitted: 2026-10-21T14:34:29.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        int[] values = new int[n];

        for (int i = 0; i < n; i++) {

            int a = in.nextInt();
            int b = in.nextInt();


            int remainder = a % b;
            int answer = (remainder == 0) ? 0 : b - remainder;
            values[i] = answer;
        }

        for (int num : values) {
            System.out.println(num);
        }

        in.close();
    }
}
