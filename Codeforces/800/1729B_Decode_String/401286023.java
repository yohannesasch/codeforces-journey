// Codeforces: https://codeforces.com/contest/1729/B
// Problem: Decode String
// Submission: https://codeforces.com/contest/1729/submission/401286023
// Language: Java 21
// Submitted: 2026-12-08T09:34:01.000Z
// Rating: 800
import java.util.Scanner;

public class Main {


    public static void solution(Scanner in) {

        int n = in.nextInt();
        in.nextLine();

        String t = in.nextLine();
        StringBuilder word = new StringBuilder();


        for (int i = t.length()-1; i >= 0 ; i--) {

            if (t.charAt(i) == '0') {
                int num = Integer.parseInt("" + t.charAt(i-2) + (t.charAt(i-1)));
                char let = (char) (num + 96);
                word.insert(0,let);
                i -=2;
            } else {
                char let = (char) (96 + (t.charAt(i) - '0'));
                word.insert(0,let);
            }

        }

        System.out.println(word.toString());

    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int q = in.nextInt();

        for (int i = 0; i < q; i++) {
            solution(in);
        }
    }
}
