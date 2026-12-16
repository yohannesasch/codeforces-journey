// Codeforces: https://codeforces.com/contest/2189/A
// Problem: Table with Numbers
// Submission: https://codeforces.com/contest/2189/submission/402193940
// Language: Java 21
// Submitted: 2026-12-14T18:18:16.000Z
// Rating: 800
import java.util.Scanner;

public class Main {

    public static void solution(Scanner in) {

        int n = in.nextInt();
        int h = in.nextInt();
        int l = in.nextInt();

        int max = Math.max(h, l);
        int min = Math.min(h, l);

        int total = 0;
        int both = 0;

        for (int i = 0; i < n; i++) {
            int current = in.nextInt();
            if (current <= max) {

                total++;

                if (current <= min) {
                    both++;
                }
            }
        }

        System.out.println(Math.min(total/2, both));
    }

    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);

        int t = in.nextInt();

        for (int i = 0; i < t; i++) {
            solution(in);
        }

    }
}
