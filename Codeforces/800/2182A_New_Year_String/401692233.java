// Codeforces: https://codeforces.com/contest/2182/A
// Problem: New Year String
// Submission: https://codeforces.com/contest/2182/submission/401692233
// Language: Java 21
// Submitted: 2026-12-11T14:48:03.000Z
// Rating: 800
import java.util.Scanner;

public class Main {

    public static void solution(Scanner in) {

        int n = in.nextInt();
        String s = in.next();

        if (s.contains("2026") || !s.contains("2025")) {
            System.out.println(0);
        } else {
            System.out.println(1);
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
