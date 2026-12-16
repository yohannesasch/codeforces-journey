// Codeforces: https://codeforces.com/contest/59/A
// Problem: Word
// Submission: https://codeforces.com/contest/59/submission/388243022
// Language: Java 21
// Submitted: 2026-08-24T12:58:19.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        String word = in.nextLine();
        int upper = 0;
        int lower = 0;

        for (int i = 0; i < word.length(); i++) {
            if (Character.isUpperCase(word.charAt(i))) {
                upper++;
            } else if (Character.isLowerCase(word.charAt(i))) {
                lower++;
            }
        }

        if (upper > lower) {
            System.out.println(word.toUpperCase());
            return;
        }
        System.out.println(word.toLowerCase());
    }
}
