// Codeforces: https://codeforces.com/contest/492/B
// Problem: Vanya and Lanterns
// Submission: https://codeforces.com/contest/492/submission/400845615
// Language: Java 21
// Submitted: 2026-12-04T14:33:06.000Z
// Rating: 1200
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int lantern = in.nextInt();
        int length = in.nextInt();

        int[] lanPosition = new int[lantern];

        for (int i = 0; i < lantern; i++) {
            lanPosition[i] = in.nextInt();
        }

        Arrays.sort(lanPosition);

        int leftEdge = lanPosition[0] - 0;
        int rightEdge = length- lanPosition[lanPosition.length -1];

        double maxRad = Math.max(leftEdge, rightEdge);

        for (int i = 0; i < lantern-1; i++) {
            int gap = lanPosition[i+1] - lanPosition[i];

            maxRad = Math.max(maxRad, gap / 2.0);
        }

        System.out.printf("%.2f\n", maxRad);
    }
}
