// Codeforces: https://codeforces.com/contest/136/A
// Problem: Presents
// Submission: https://codeforces.com/contest/136/submission/395232712
// Language: Java 21
// Submitted: 2026-10-19T14:24:10.000Z
// Rating: 800
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int friends = in.nextInt();
        int[] gifts = new int[friends + 1];

        for (int i = 1; i <= friends; i++) {
            int reciever = in.nextInt();

            gifts[reciever] = i;
        }



        for (int i = 1;  i <= friends; i++) {
            System.out.print(gifts[i] + " ");
        }



    }
}
