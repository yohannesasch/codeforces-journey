// Codeforces: https://codeforces.com/contest/546/A
// Problem: Soldier and Bananas
// Submission: https://codeforces.com/contest/546/submission/389124811
// Language: Java 21
// Submitted: 2026-09-01T17:33:31.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int k = in.nextInt();
        int n = in.nextInt();
        int w = in.nextInt();

        int totalAmount = 0;
        for (int i = 1; i <= w; i++) {
            totalAmount += (i * k);
        }

        System.out.println(Math.max(0,totalAmount - n));

    }
}
