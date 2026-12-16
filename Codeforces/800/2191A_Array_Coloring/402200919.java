// Codeforces: https://codeforces.com/contest/2191/A
// Problem: Array Coloring
// Submission: https://codeforces.com/contest/2191/submission/402200919
// Language: Java 21
// Submitted: 2026-12-14T19:36:31.000Z
// Rating: 800
import java.util.Scanner;

public class Main {

    public static void solution(Scanner in) {

        int n = in.nextInt();

        int[] arr = new int[n+1];

        for (int i = 0; i < n; i++) {
            int curr = in.nextInt();
            arr[curr] = i;
        }

        boolean ok = true;

        for (int i = 1 ;i < n; i++) {
            if (arr[i] % 2 == arr[i+1] % 2) {
                ok = false;
                break;
            }
        }

        System.out.println(ok ? "YES" : "NO");
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int t = in.nextInt();
        for (int i = 0; i < t; i++) {
            solution(in);
        }
    }
}
