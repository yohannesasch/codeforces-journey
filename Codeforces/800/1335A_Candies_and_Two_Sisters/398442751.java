// Codeforces: https://codeforces.com/contest/1335/A
// Problem: Candies and Two Sisters
// Submission: https://codeforces.com/contest/1335/submission/398442751
// Language: Java 21
// Submitted: 2026-11-13T14:30:29.000Z
// Rating: 800
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void solution(Scanner in) {

        int candies = in.nextInt();

        if (candies % 2 == 0) {
            System.out.println(candies / 2 - 1);
        } else {
            System.out.println(candies / 2);
        }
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
