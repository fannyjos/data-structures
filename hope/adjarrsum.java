import java.util.*;
public class adjarrsum{
    public static void main(){
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int[] arr= new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int prev=arr[0];
        arr[0]=arr[1];
        for(int i=1;i<n-1;i++){
            int temp = arr[i];
            arr[i]=prev+arr[i+1];
            prev=temp;
        }
        arr[n-1] = prev;
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }
    }
}