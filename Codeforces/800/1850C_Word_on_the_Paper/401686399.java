// Codeforces: https://codeforces.com/contest/1850/C
// Problem: Word on the Paper
// Submission: https://codeforces.com/contest/1850/submission/401686399
// Language: Java 21
// Submitted: 2026-12-11T13:57:25.000Z
// Rating: 800
import java.util.Scanner;

public class Main {

    public static void solution(Scanner in) {

        StringBuffer word = new StringBuffer();

        for (int i = 0; i < 8; i++) {
            String row = in.next();
            for (int j = 0; j < 8; j++) {
                char current = row.charAt(j);
                if (current != '.') {
                    word.append(current);
                }
            }
            in.nextLine();
        }

        System.out.println(word.toString());
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int t = in.nextInt();

        for (int i = 0; i < t; i++) {
            solution(in);
        }
    }
}
