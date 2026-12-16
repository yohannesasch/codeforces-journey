// Codeforces: https://codeforces.com/contest/996/A
// Problem: Hit the Lottery
// Submission: https://codeforces.com/contest/996/submission/395706502
// Language: Java 21
// Submitted: 2026-10-23T13:36:58.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        int[] bills = {100, 20, 10, 5, 1};
        int counter = 0;

        for (int bill : bills) {
            if (bill <= n) {
                counter += n / bill;
                n = n % bill;
            }
        }


        System.out.println(counter);
  }
}
