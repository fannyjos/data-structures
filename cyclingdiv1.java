import java.util.*;
public class cyclingdiv1{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int arr[] = new int[n+1];
            for(int i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            int max=0;
            long m = 0;
            arr[n]=arr[0];
            for(int i=0;i<n;i++){
                m = Math.max(m,arr[i]);
                max = max+ Math.max(arr[i],arr[i+1]);
            }
            System.out.println(max-m);
        }
    } 
}