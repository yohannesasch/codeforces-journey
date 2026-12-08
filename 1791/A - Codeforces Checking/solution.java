import java.util.Scanner;
 
public class Main {
    public static void main(String[] args) {
 
        Scanner in = new Scanner(System.in);
 
        String cf = "codeforces";
 
        int n = in.nextInt();
 
        for (int i = 0; i < n; i++) {
 
            char letter = in.next().charAt(0);
 
            if (cf.contains(String.valueOf(letter))) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
    }
}