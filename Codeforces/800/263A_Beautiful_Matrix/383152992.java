// Codeforces: https://codeforces.com/contest/263/A
// Problem: Beautiful Matrix
// Submission: https://codeforces.com/contest/263/submission/383152992
// Language: Java 21
// Submitted: 2026-07-17T12:00:54.000Z
// Rating: 800
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in  = new Scanner(System.in);
        int[][] matrix = new int[5][5];
        int row =0;
        int column =0;
        for (int i=0; i<5; i++) {
            for (int j=0; j<5; j++) {
                matrix[i][j] = in.nextInt();
                if (matrix[i][j]==1) {

                    row = i;
                    column = j;
                }

            }
        }
        int beautifulMatrix = Math.abs(row-2) + Math.abs(column-2);
        System.out.println(beautifulMatrix);
    }
}
