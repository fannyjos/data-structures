import java.util.*;
public class hope1{
    public static void main(){
        Scanner sc= new Scanner(System.in);
        String s= sc.nextLine();
        int cnt = 0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch== '('){
                cnt++;
            }
            else{
                cnt--;
                if(cnt < 0){
                    System.out.println("not valid");
                    return;
                }
            }
        }
        if(cnt == 0){
            System.out.println("valid");
        }
        else{
            System.out.println("not valid");
        }
    }
}