// Codeforces: https://codeforces.com/contest/734/A
// Problem: Anton and Danik
// Submission: https://codeforces.com/contest/734/submission/385868117
// Language: Java 21
// Submitted: 2026-08-06T10:28:45.000Z
// Rating: 800
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int game = in.nextInt();
        in.nextLine();
        String result = in.nextLine().toUpperCase();

        int anton = 0;
        int danik = 0;

        for (int i = 0; i < game; i++) {
            if (result.charAt(i) == 'A') {
                anton++;
            } else {
                danik++;
            }
        }
        if (anton > danik) {
            System.out.println("Anton");
        } else if (anton < danik) {
            System.out.println("Danik");
        } else {
            System.out.println("Friendship");
        }
    }
}
