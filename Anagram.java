import java.util.*;
public class Anagram{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        String str1 = sc.nextLine();
        String str2 = sc.nextLine();
        if(str1.length()!=str2.length()){
            System.out.println("no");
            return;
        }
        int n = str1.length();
        char[] str1a = str1.toCharArray();
        char[] str2a = str2.toCharArray();
        Arrays.sort(str1a);
        Arrays.sort(str2a);
        for(int i=0;i<n;i++){
            if(str1a[i]!=str2a[i]){
                System.out.println("no");
                return;
            }
        }
        System.out.println("yes");
    }
}