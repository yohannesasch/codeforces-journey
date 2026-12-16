// Codeforces: https://codeforces.com/contest/1367/A
// Problem: Short Substrings
// Submission: https://codeforces.com/contest/1367/submission/397593238
// Language: Java 21
// Submitted: 2026-11-06T14:48:27.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        in.nextLine();

        for (int i = 0; i < n; i++) {

            String letters = in.nextLine();

            StringBuilder result = new StringBuilder();


            for (int j = 0; j < letters.length(); j += 2) {
                result.append(letters.charAt(j));
            }

            result.append(letters.charAt(letters.length()-1));

            System.out.println(result.toString());
        }
    }
}
