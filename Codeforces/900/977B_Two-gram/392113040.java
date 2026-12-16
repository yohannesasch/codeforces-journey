// Codeforces: https://codeforces.com/contest/977/B
// Problem: Two-gram
// Submission: https://codeforces.com/contest/977/submission/392113040
// Language: Java 21
// Submitted: 2026-09-26T05:34:11.000Z
// Rating: 900

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int number = in.nextInt();
        in.nextLine();
        String letters = in.nextLine();


        Map<String, Integer> map = new HashMap<>();



        for (int i = 0; i < number - 1; i++) {
            String gram = letters.substring(i, i+2);
            map.put(gram, map.getOrDefault(gram, 0) + 1);
        }

        String mostFrequent = "";
        int maxCount = 0;

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                mostFrequent = entry.getKey();
            }
        }
        System.out.println(mostFrequent);

    }
}
