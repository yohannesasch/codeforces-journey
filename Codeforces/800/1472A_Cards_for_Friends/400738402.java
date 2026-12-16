// Codeforces: https://codeforces.com/contest/1472/A
// Problem: Cards for Friends
// Submission: https://codeforces.com/contest/1472/submission/400738402
// Language: Java 21
// Submitted: 2026-12-03T14:23:53.000Z
// Rating: 800
import java.util.Scanner;

public class Main {

    public static void soluton(Scanner in) {

        int w = in.nextInt();
        int h = in.nextInt();
        int n = in.nextInt();

        long eachPiece = 1;

        while (w % 2 == 0) {

            w /= 2;
            eachPiece *= 2;
        }
         while (h % 2 ==0) {

             h /= 2;
             eachPiece *= 2;
         }

         if (eachPiece >= n) {
             System.out.println("YES");
         } else {
             System.out.println("NO");
         }
    }


    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int t = in.nextInt();

        for (int i = 0; i < t; i++) {
            soluton(in);
        }

    }
}
