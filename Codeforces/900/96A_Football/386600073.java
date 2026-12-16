// Codeforces: https://codeforces.com/contest/96/A
// Problem: Football
// Submission: https://codeforces.com/contest/96/submission/386600073
// Language: Java 21
// Submitted: 2026-08-11T11:05:15.000Z
// Rating: 900
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String position = in.nextLine();
        int counter = 1;
        boolean dang = false;

        for (int i=1; i<position.length(); i++) {
            if (position.charAt(i) == position.charAt(i-1)) {
                counter++;
            } else {
                counter = 1;
            }

            if (counter >= 7) {
                dang = true;
                break;
            }
        }

        if (dang) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
