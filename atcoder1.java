import java.util.*;
public class atcoder1{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        int arr[] = new int[n];
        for(int i =0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int cnt =0;
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(j-i == arr[i]+arr[j]){
                    cnt++;
                }
            }
        }
        System.out.println(cnt);
    }
}