// Codeforces: https://codeforces.com/contest/791/A
// Problem: Bear and Big Brother
// Submission: https://codeforces.com/contest/791/submission/386020480
// Language: Java 21
// Submitted: 2026-08-07T05:16:43.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        
        int limak = in.nextInt();
        int bob = in.nextInt();
        int year = 0;

        while (limak <= bob) {
            limak *= 3;
            bob *= 2;
            year++;

        }

        System.out.println(year);
    }
}
