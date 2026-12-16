// Codeforces: https://codeforces.com/contest/2178/B
// Problem: Impost or Sus
// Submission: https://codeforces.com/contest/2178/submission/401766627
// Language: Java 21
// Submitted: 2026-12-11T16:14:37.000Z
// Rating: 900
import java.util.Scanner;

public class Main {

    public static void solution(Scanner in) {

        String s = in.next();

        StringBuilder word = new StringBuilder(s);

        int counter = 0;

        if (s.charAt(0) ==  'u') {
            word.setCharAt(0, 's');
            counter++;
        }
        if (s.charAt(s.length() -1) == 'u') {
            word.setCharAt(word.length() -1, 's');
            counter++;
        }

        for (int i = 0; i < word.length() -1; i++) {
            if (word.charAt(i) == 'u' && word.charAt(i + 1) == 'u') {
                word.setCharAt(i+1, 's');
                counter++;
            }
        }

        System.out.println(counter);

    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int t = in.nextInt();
        for (int i = 0; i < t; i++) {
            solution(in);
        }
    }
}
