// Codeforces: https://codeforces.com/contest/231/A
// Problem: Team
// Submission: https://codeforces.com/contest/231/submission/381834781
// Language: Java 21
// Submitted: 2026-07-09T10:17:34.000Z
// Rating: 800
import java.util.Scanner;
public class Main{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();
        int a;
        int b;
        int c;
        int solved=0;
        for(int i=0;i<n;i++){
            a=in.nextInt();
            b=in.nextInt();
            c=in.nextInt();
            if(a+b+c >= 2){
                solved++;
            }
        }
        System.out.println(solved);

    }
}
