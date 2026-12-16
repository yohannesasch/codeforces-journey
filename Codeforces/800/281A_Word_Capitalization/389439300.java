// Codeforces: https://codeforces.com/contest/281/A
// Problem: Word Capitalization
// Submission: https://codeforces.com/contest/281/submission/389439300
// Language: Java 21
// Submitted: 2026-09-05T09:17:06.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        String word = in.nextLine();
        char firstLetter =
                Character.toUpperCase(word.charAt(0));
        

        System.out.println(firstLetter + word.substring(1));

    }
}
