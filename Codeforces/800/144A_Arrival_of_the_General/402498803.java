// Codeforces: https://codeforces.com/contest/144/A
// Problem: Arrival of the General
// Submission: https://codeforces.com/contest/144/submission/402498803
// Language: Java 21
// Submitted: 2026-12-16T17:34:49.000Z
// Rating: 800
import java.util.Scanner;

public class AArrivalOfTheGeneral {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        int first = in.nextInt();

        int max = first;
        int maxIndex = 1;

        int min = first;
        int minIndex = 1;

        for (int i = 2; i <= n; i++) {
            int current = in.nextInt();

            if (current > max) {
                max = current;
                maxIndex = i;
            }

            if (current <= min) {
                min = current;
                minIndex = i;
            }
        }


        int moves = (maxIndex - 1) + (n - minIndex);

        if (maxIndex > minIndex) {
            moves--;
        }

        System.out.println(moves);

    }
}




