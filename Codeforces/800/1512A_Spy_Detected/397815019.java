// Codeforces: https://codeforces.com/contest/1512/A
// Problem: Spy Detected!
// Submission: https://codeforces.com/contest/1512/submission/397815019
// Language: Java 21
// Submitted: 2026-11-08T05:58:38.000Z
// Rating: 800
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int cases = in.nextInt();
        in.nextLine();

        for (int i = 0; i < cases; i++ ) {

            int count = in.nextInt();
            in.nextLine();

            int[] numbers = new int[count];

            Map<Integer, Integer> freq = new HashMap<>();

            for (int j = 0; j < count; j++) {
                numbers[j] = in.nextInt();

                freq.put(numbers[j], freq.getOrDefault(numbers[j], 0) + 1);
            }

            for (int k = 0; k < count; k++) {
                if (freq.get(numbers[k]) == 1){
                    System.out.println(k + 1);
                    break;
                }

            }
        }
        in.close();
    }
}
