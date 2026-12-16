// Codeforces: https://codeforces.com/contest/2200/C
// Problem: Specialty String
// Submission: https://codeforces.com/contest/2200/submission/402428649
// Language: Java 21
// Submitted: 2026-12-16T08:15:28.000Z
// Rating: 900
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;


public class Main {

    public static void solution(Scanner in) {

        int n  = in.nextInt();
        in.nextLine();

        String s = in.next();

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            char curr = s.charAt(i);
                if (!stack.isEmpty() && curr == stack.peek()) {
                    stack.pop();
                } else {
                    stack.push(curr);
                }
            
        }

        System.out.println(stack.isEmpty() ? "YES" : "NO");


    } 

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int tests = in.nextInt();

        for (int i = 0; i < tests; i++) {
            solution(in);
        }
    }
}
