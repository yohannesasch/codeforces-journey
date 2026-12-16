// Codeforces: https://codeforces.com/contest/1512/A
// Problem: Spy Detected!
// Submission: https://codeforces.com/contest/1512/submission/398055088
// Language: Java 21
// Submitted: 2026-11-10T16:15:13.000Z
// Rating: 800
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void solution(Scanner in) {

        int n = in.nextInt();

        int[] numbers = new int[n];
        Map<Integer, Integer> freq = new HashMap<>();

        for (int i = 0; i < n; i++) {
            numbers[i] = in.nextInt();

            freq.put(
                numbers[i],
                freq.getOrDefault(numbers[i], 0) + 1
            );
        }

        for (int k = 0; k < n; k++) {

            if (freq.get(numbers[k]) == 1) {
                System.out.println(k + 1);
                break;
            }
        }
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int t = in.nextInt();

        for (int i = 0; i < t; i++) {
            solution(in);
        }

        in.close();
    }
}
