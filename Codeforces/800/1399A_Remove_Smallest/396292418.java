// Codeforces: https://codeforces.com/contest/1399/A
// Problem: Remove Smallest
// Submission: https://codeforces.com/contest/1399/submission/396292418
// Language: Java 21
// Submitted: 2026-10-27T12:56:51.000Z
// Rating: 800
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int t = in.nextInt();

        for (int i = 0; i < t; i++ ) {

            int n = in.nextInt();
            int[] integers = new int[n];

            for (int j = 0; j < n; j++) {
                integers[j] = in.nextInt();
            }

            Arrays.sort(integers);

            boolean possible = true;

            for (int k = 1; k < n; k++) {
                if (integers[k] - integers[k-1] > 1) {
                    possible = false;
                    break;
                }
            }

            if (possible) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        in.close();

    }
}
