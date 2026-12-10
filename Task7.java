import java.util.Scanner;
public class Task7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int total = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            total += arr[i];
        }
        int left = 0;
        int min = Integer.MAX_VALUE;
        int index = -1;
        for (int i = 0; i < n; i++) {
            int right = total - left - arr[i];
            int diff = Math.abs(left - right);
            if (diff < min) {
                min = diff;
                index = i;
            }
            left += arr[i];
        }
        System.out.println("Index: " + index);
        System.out.println("Minimum Difference: " + min);
    }
}