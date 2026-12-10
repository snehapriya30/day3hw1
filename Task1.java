import java.util.*;
public class Task1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        int total=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            total+=arr[i];
        }
        int leftsum=0;
        for(int i=0;i<n;i++){
            int rightsum=total-leftsum-arr[i];
            if(leftsum==rightsum){
                System.out.println(i);
                return;
            }
            leftsum+=arr[i];
        }
        System.out.println("no equilibrium...");
    }
}
