// Codeforces: https://codeforces.com/contest/266/A
// Problem: Stones on the Table
// Submission: https://codeforces.com/contest/266/submission/384972935
// Language: Java 21
// Submitted: 2026-07-31T10:23:17.000Z
// Rating: 800
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int noStone = in.nextInt();
        in.nextLine();
        String color = in.nextLine();
        int noRemoved = 0;

        for (int i = 1; i < noStone; i++) {
            if (color.charAt(i) == color.charAt(i - 1)) {
                noRemoved++;
            }
        }
        System.out.println(noRemoved);
    }
}
