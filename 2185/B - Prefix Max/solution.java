import java.util.Scanner;
 
public class Main {
 
    public static void solution(Scanner in) {
        
    
        int n = in.nextInt();
 
        int[] arr = new int[n];
 
        int highest = 0;
        int highestIndex = 0;
 
        for (int i = 0; i < arr.length; i++) {
        
            int cur = in.nextInt();
 
            if (cur > highest) {
                highest = cur;
                highestIndex = i;
            }
            arr[i] = cur;
        }
 
        int temp = arr[0];
        arr[0] = highest;
        arr[highestIndex] = temp;
 
 
        int max = 0;
        int maxSum = 0;
 
        for (int i = 0; i < arr.length; i++) {
            max = Math.max(max,arr[i] );
            maxSum += max;
        
        }
        
        System.out.println(maxSum);
 
    }
 
 
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
 
        int t = in.nextInt();
 
        for (int i = 0; i < t; i++) {
            solution(in);
        }
    }
}