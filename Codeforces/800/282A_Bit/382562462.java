// Codeforces: https://codeforces.com/contest/282/A
// Problem: Bit++
// Submission: https://codeforces.com/contest/282/submission/382562462
// Language: Java 21
// Submitted: 2026-07-14T13:56:49.000Z
// Rating: 800
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int x =0;
        
        for (int i =0; i<n; i++){
            String s = in.next();
            if (s.charAt(1)=='+'  ){
                ++x;
            } else if ( s.charAt(1)=='-'  ){
                --x;
            }
        }
        System.out.println(x);
    }
}
