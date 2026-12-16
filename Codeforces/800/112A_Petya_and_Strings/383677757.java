// Codeforces: https://codeforces.com/contest/112/A
// Problem: Petya and Strings
// Submission: https://codeforces.com/contest/112/submission/383677757
// Language: Java 21
// Submitted: 2026-07-21T08:36:46.000Z
// Rating: 800
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String firstString = in.nextLine().toLowerCase();
        String secondString = in.nextLine().toLowerCase();

        int  lexoResult = firstString.compareTo(secondString);

        if (lexoResult > 0)
            System.out.println(1);
        else if (lexoResult < 0)
            System.out.println(-1);
        else
            System.out.println(0);



    }
}
