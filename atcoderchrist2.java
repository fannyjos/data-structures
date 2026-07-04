import java.util.*;
public class atcoderchrist2{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int R = sc.nextInt();
    int C = sc.nextInt();
    int N = sc.nextInt();
    int arr[][] = new int[R][C];
    HashMap<Integer, Integer> map = new HashMap<>();
    for(int i = 0; i < R; i++){
      for(int j = 0; j < C; j++){
        arr[i][j] = sc.nextInt();
        map.put(arr[i][j],i);
      }
    }
    int sum[] = new int[R];
    int max = Integer.MIN_VALUE;
    for(int i = 0; i < N; i++){
      int num = sc.nextInt();
      if(map.containsKey(num)){
        sum[map.get(num)]++;
      }
    }
    for(int i = 1; i < R ; i++){
      max = Math.max(sum[i],max);
    }
    System.out.println(max);
  }
}