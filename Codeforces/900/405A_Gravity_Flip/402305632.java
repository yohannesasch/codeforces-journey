// Codeforces: https://codeforces.com/contest/405/A
// Problem: Gravity Flip
// Submission: https://codeforces.com/contest/405/submission/402305632
// Language: Java 21
// Submitted: 2026-12-15T14:34:04.000Z
// Rating: 900
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n = in.nextInt();

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = in.nextInt();
        }

        Arrays.sort(nums);

        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}
