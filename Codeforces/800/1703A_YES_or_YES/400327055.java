// Codeforces: https://codeforces.com/contest/1703/A
// Problem: YES or YES?
// Submission: https://codeforces.com/contest/1703/submission/400327055
// Language: Java 21
// Submitted: 2026-11-29T14:14:07.000Z
// Rating: 800
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        in.nextLine();

        for (int i = 0; i < n; i++) {

            String input = in.nextLine();

            if (input.equalsIgnoreCase("YES")) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }

    }
}
