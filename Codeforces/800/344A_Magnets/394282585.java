// Codeforces: https://codeforces.com/contest/344/A
// Problem: Magnets
// Submission: https://codeforces.com/contest/344/submission/394282585
// Language: Java 21
// Submitted: 2026-10-12T13:47:52.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int group = 1;

        int pre = in.nextInt();

        for (int i = 1; i < n; i++) {
            int current = in.nextInt();
            if (current == pre) {
                pre = current;
            } else {
                group++;
                pre = current;
            }
        }

        System.out.println(group);
    }
}
