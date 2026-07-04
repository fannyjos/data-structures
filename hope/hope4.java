import java.util.*;
public class hope4{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        int carry =0;
        String s="";
        while(n1>0 || n2>0){
            int rem1 = n1%10;
            int rem2 = n2%10;
            int sum = rem1+rem2+carry;
            if(sum>9){
                carry = 1;
                s='1'+s;
            }
            else if(sum<0){
                s='0'+s;
                carry=0;
            }
            n1=n1/10;
            n2=n2/10;
        }
        System.out.println(s);
    }
}