// Codeforces: https://codeforces.com/contest/1352/A
// Problem: Sum of Round Numbers
// Submission: https://codeforces.com/contest/1352/submission/398054634
// Language: Java 21
// Submitted: 2026-11-10T16:10:37.000Z
// Rating: 800
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void solution(Scanner in) {

        String numString = String.valueOf(in.nextInt());

        List<Integer> list = new ArrayList<>();

        int number = Integer.valueOf(numString);
        int mult = 1;
        int counter = 0;

        for (int i = 0; i < numString.length(); i++) {

            int lastDigit = number % 10;

            int round = lastDigit * mult;

            if (round > 0) {
                list.add(round);
                counter++;
            }

            number /= 10;
            mult *= 10;
        }

        System.out.println(counter);
        list.forEach(integer -> System.out.print(integer + " "));
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        for (int i = 0; i < n; i++) {
            solution(in);
        }

        in.close();
    }
}
