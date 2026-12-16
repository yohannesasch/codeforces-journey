// Codeforces: https://codeforces.com/contest/977/A
// Problem: Wrong Subtraction
// Submission: https://codeforces.com/contest/977/submission/398814007
// Language: Java 21
// Submitted: 2026-11-16T17:30:20.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int number = in.nextInt();
        int k = in.nextInt();

        for (int i = 0; i < k; i++) {

            if (number % 10 == 0) {
                number /= 10;
            } else {
                number--;
            }
        }

        System.out.println(number);
    }
}
