
import java.util.*;
public class pattern{
    public static void main(){
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        int s = 0;
        for(int i=1;i<=n;i++){
            if(i%2!=0){
                s = (n*i)-(n-1);
            }
            else{
                s= (n*i);
            }
            for(int j=1;j<=n;j++){
                if(i%2!=0){
                    System.out.print(s++ +" ");
                }
                else{
                    System.out.print(s-- + " ");
                }
            }
            System.out.println();
        }
    }
}