import java.util.*;
public class hope2{
    public static void main(){
        Scanner sc = new Scanner (System.in);
        int n= sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n ;i++){
            arr[i] = sc.nextInt();
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            int rem = arr[i]%10;
            map.put(rem, (map.getOrDefault(rem,0))+1);
        }
        for(int freq: map.values()){
            if(map.keyValue(freq)
        }
    }
}
//how many pairs of two nums in the array is divisble by 10;
