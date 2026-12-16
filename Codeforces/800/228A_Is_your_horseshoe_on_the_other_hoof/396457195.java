// Codeforces: https://codeforces.com/contest/228/A
// Problem: Is your horseshoe on the other hoof?
// Submission: https://codeforces.com/contest/228/submission/396457195
// Language: Java 21
// Submitted: 2026-10-28T16:33:04.000Z
// Rating: 800
import java.util.Set;
import java.util.HashSet;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < 4; i++) {
            set.add(in.nextInt());
        }

        System.out.println(4 - set.size());
        
        in.close();
    }
}
