import java.util.*;
public class hope10{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        String s= sc.nextLine();
        char arr[] = s.toCharArray();
        Arrays.sort(arr);
        int cnt =0;
        String str = new String(arr);
        for(int i=0;i<arr.length;i++){
            if(arr[i]==s.charAt(i)){
                cnt++;
            }
        }
        System.out.println(cnt);
    }
}