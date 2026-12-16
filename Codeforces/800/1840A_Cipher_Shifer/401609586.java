// Codeforces: https://codeforces.com/contest/1840/A
// Problem: Cipher Shifer
// Submission: https://codeforces.com/contest/1840/submission/401609586
// Language: Java 21
// Submitted: 2026-12-10T19:07:49.000Z
// Rating: 800
import java.util.Scanner;

public class Main {

    public static void solution(Scanner in) {

        int t = in.nextInt();
        in.nextLine();

        String s = in.nextLine();

        StringBuffer word = new StringBuffer();

        char current = s.charAt(0);

        for (int i = 1; i < t ; i++) {

            if (current == s.charAt(i)) {
                word.append(current);

                if (i + 1 < t) {
                    current = s.charAt(i + 1);
                    i++;
                }
            }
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
