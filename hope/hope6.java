import java.util.*;
public class hope6{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        HashMap<Character, Integer> map = new LinkedHashMap<>();
        for(int i=0;i<s.length();i++){
            char ch= s.charAt(i);
            map.put(ch, (map.getOrDefault(ch,0))+1);
        }
        for(char ch : map.keySet()){
            System.out.print(ch+" "+map.get(ch)+"  ");
        }
    }
}