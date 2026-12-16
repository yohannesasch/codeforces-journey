// Codeforces: https://codeforces.com/contest/144/A
// Problem: Arrival of the General
// Submission: https://codeforces.com/contest/144/submission/395579289
// Language: Java 21
// Submitted: 2026-10-22T12:46:50.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        int first = in.nextInt();

        int shortest = first;
        int shortestIndex = 1;
        int tallest = first;
        int tallestIndex = 1;

        for (int i = 2; i <= n; i++) {
            int height = in.nextInt();

            if (height <= shortest) {
                shortest = height;
                shortestIndex = i;
            }

            if (height > tallest) {
                tallest = height;
                tallestIndex = i;
            }
        }

        int moves = (tallestIndex - 1) + (n - shortestIndex);

        if (tallestIndex > shortestIndex) {
            moves--;
        }

        System.out.println(moves);    }
}
