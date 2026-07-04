import java.util.*;
public class codeforce1{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t!=0){
            int n = sc.nextInt();
            int arr[] = new int[n];
            for(int i=0; i<n; i++){
                arr[i] = sc.nextInt();
            }
            int till = 0;
            int sum = 0;
            int score = 0;
            for(int i =0; i<=n/2; i++){
                if(till>= arr[i]-1){
                    till+=arr[i];
                }
                else{
                    till = till+1;
                    break;
                }
            }
            if(arr[0] == 0){
                till=till+1;
            }
            for(int i=(n/2)+1;i<n;i++){
                sum+=arr[i];
            }
            score = sum+till;
            System.out.println(score);
            t--;
        }
    }
}