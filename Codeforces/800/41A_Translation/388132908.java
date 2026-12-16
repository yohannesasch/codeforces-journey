// Codeforces: https://codeforces.com/contest/41/A
// Problem: Translation
// Submission: https://codeforces.com/contest/41/submission/388132908
// Language: Java 21
// Submitted: 2026-08-23T11:37:47.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        String word1 = in.nextLine();
        String word2 = in.nextLine();

        StringBuilder sb = new StringBuilder(word2);
        String arr = sb.reverse().toString();

        if (word1.equals(arr)) {
            System.out.println("YES");

        } else {
            System.out.println("NO");
        }


    }
}
