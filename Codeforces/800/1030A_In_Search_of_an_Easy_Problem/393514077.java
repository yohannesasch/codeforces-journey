// Codeforces: https://codeforces.com/contest/1030/A
// Problem: In Search of an Easy Problem
// Submission: https://codeforces.com/contest/1030/submission/393514077
// Language: Java 21
// Submitted: 2026-10-07T14:17:26.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        in.nextLine();
        for (int i = 0; i < n; i++) {
            int input = in.nextInt();

            if (input == 1) {
                System.out.println("HARD");
                return;
            }
        }

        System.out.println("EASY");
    }
}
