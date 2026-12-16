// Codeforces: https://codeforces.com/contest/427/A
// Problem: Police Recruits
// Submission: https://codeforces.com/contest/427/submission/394702639
// Language: Java 21
// Submitted: 2026-10-15T13:59:24.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int event = in.nextInt();

        int crime = 0;
        int police = 0;

        for (int i = 0; i < event; i++) {

            int ints = in.nextInt();

            if (ints > 0 ) {
                police += ints;
            } else {

                if (police > 0) {
                    police--;
                }  else {
                    crime++;
                }
            }
        }
        System.out.println(crime);
    }
}
