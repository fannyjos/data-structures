import java.util.*;
public class hope3{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int i=0;
        StringBuilder str = new StringBuilder();
        while(i<s.length()){
            int j=i;
            while(j+1<s.length() && (s.charAt(j+1)-s.charAt(j)==1)){
                j++;
            }
            if(j>i){
            str.append(s.charAt(i)).append("-").append(s.charAt(j));
            }
            else{
                str.append(s.charAt(i));
            }
            i=j+1;
        }
        System.out.println(str.toString());
    }
}