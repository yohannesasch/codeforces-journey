import java.util.Scanner;
 
public class Main {
 
    public static void solution(Scanner in) {
 
        int n = in.nextInt();
        String s = in.next();
 
        int iLength = 1;
 
        for (int i = 1; i < n; i++) {
            if (s.charAt(i) != s.charAt(i -1)) {
                iLength++;
            }
        }
 
        int drop = 0;
        for (int i = 1; i < n-1; i++) {
 
            char left = s.charAt(i-1);
            char mid = s.charAt(i);
            char right = s.charAt(i+1);
 
            if (mid != left && mid != right) {
                if (left == right) {
                    drop = Math.max(drop, 2);
                } else {
                    drop = Math.max(drop, 1);
                }
            }
        }
 
        System.out.println(iLength - drop);
    }
 
    public static void main(String[] args) {
 
        Scanner in = new Scanner(System.in);
 
        int t = in.nextInt();
 
        for (int i = 0; i < t; i++) {
            solution(in);
        }
    }
}