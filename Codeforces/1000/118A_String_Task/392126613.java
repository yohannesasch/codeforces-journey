// Codeforces: https://codeforces.com/contest/118/A
// Problem: String Task
// Submission: https://codeforces.com/contest/118/submission/392126613
// Language: Java 21
// Submitted: 2026-09-26T07:23:49.000Z
// Rating: 1000
import java.util.Scanner;

public class Main {

    public static boolean isVowel(char c) {
        return c == 'a' || c == 'o' || c == 'y' || c =='e' || c == 'u' || c == 'i';
    }
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        String input = in.nextLine().toLowerCase();

        StringBuilder output = new StringBuilder();

        for (int i = 0; i < input.length(); i++) {
            char current = input.charAt(i);
            if (!isVowel(current)) {
                output.append(".");
                output.append(current);
            }
        }

        System.out.println(output.toString());


    }
}
