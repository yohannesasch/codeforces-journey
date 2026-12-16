// Codeforces: https://codeforces.com/contest/1619/A
// Problem: Square String?
// Submission: https://codeforces.com/contest/1619/submission/402348490
// Language: Java 21
// Submitted: 2026-12-15T16:00:57.000Z
// Rating: 800
import java.util.Scanner;

public class Main {

    public static void solution(Scanner in) {
        String string = in.next();

        if (string.length() % 2 != 0) {
            System.out.println("NO");
            return;
        }

        int mid = string.length() / 2;

        if (string.substring(0,mid).equals(string.substring(mid, string.length()))) {
            System.out.println("YES");
    
        } else {
            System.out.println("NO");
        }

        
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int t = in.nextInt();

        for (int i = 0; i < t; i++) {
            solution(in);
        }
    }
}
