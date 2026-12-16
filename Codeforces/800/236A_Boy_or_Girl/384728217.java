// Codeforces: https://codeforces.com/contest/236/A
// Problem: Boy or Girl
// Submission: https://codeforces.com/contest/236/submission/384728217
// Language: Java 21
// Submitted: 2026-07-29T08:23:35.000Z
// Rating: 800
import java.util.Scanner;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String name = in.nextLine().toLowerCase();

        HashSet<Character> chars = new HashSet<>();

        for (int i = 0; i < name.length(); i++) {
            chars.add(name.charAt(i));
        }
        if (chars.size() % 2 == 0) {
            System.out.println("CHAT WITH HER!");
        } else {
            System.out.println("IGNORE HIM!");
        }
    }
}
