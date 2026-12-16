// Codeforces: https://codeforces.com/contest/723/A
// Problem: The New Year: Meeting Friends
// Submission: https://codeforces.com/contest/723/submission/394827057
// Language: Java 21
// Submitted: 2026-10-16T14:18:04.000Z
// Rating: 800
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int[] cordinates = new int[3];

        for (int i = 0; i < 3; i++) {
            cordinates[i] = in.nextInt();
        }

        Arrays.sort(cordinates);

        int distance = Math.abs(cordinates[0] - cordinates[1]) 
                        + Math.abs(cordinates[2] - cordinates[1]);


        System.out.println(distance);
    }
}
