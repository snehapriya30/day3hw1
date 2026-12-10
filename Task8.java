import java.util.Scanner;
public class Task8 {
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
        boolean found = false;
        for (int i = 0; i < n - 1; i++) {
            left += arr[i];
            int right = total - left;
            if (left == right) {
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Array can be divided");
        } else {
            System.out.println("Array cannot be divided");
        }
    }
}