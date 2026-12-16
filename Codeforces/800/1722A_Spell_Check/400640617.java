// Codeforces: https://codeforces.com/contest/1722/A
// Problem: Spell Check
// Submission: https://codeforces.com/contest/1722/submission/400640617
// Language: Java 21
// Submitted: 2026-12-02T14:55:24.000Z
// Rating: 800
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void solution(Scanner in) {

        int s = in.nextInt();
        in.nextLine();

        String input = in.nextLine();


        if (s != 5) {
            System.out.println("NO");
            return;
        }

        String name = "Timur";
        
        char[] charName = name.toCharArray();
        char[] charInput = input.toCharArray();

        Arrays.sort(charName);
        Arrays.sort(charInput);

        if (Arrays.equals(charName, charInput)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }

    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        for (int i = 0; i < n; i++) {
            solution(in);
        }
    }
}
