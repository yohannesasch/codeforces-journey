// Codeforces: https://codeforces.com/contest/69/A
// Problem: Young Physicist
// Submission: https://codeforces.com/contest/69/submission/386329648
// Language: Java 21
// Submitted: 2026-08-09T13:50:07.000Z
// Rating: 1000
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int line = in.nextInt();
        in.nextLine();

        int sumX = 0;
        int sumY = 0;
        int sumZ = 0;

        for (int i=0; i<line; i++) {
            sumX += in.nextInt();
            sumY += in.nextInt();
            sumZ += in.nextInt();
        }

        if (sumX == 0 && sumY == 0 && sumZ == 0) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
