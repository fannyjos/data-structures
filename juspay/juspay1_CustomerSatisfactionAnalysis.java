import java.util.*;
public class juspay1_CustomerSatisfactionAnalysis{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();       
        }
        while(q-->0){
            int wsize = sc.nextInt();
            TreeMap<Integer, Integer> tm = new TreeMap<>();
            for(int i=0;i<wsize;i++){
                add(tm,arr,i);
            }
            PriorityQueue<Integer> minheap = new PriorityQueue<>();
            minheap.add(tm.lastKey());
            int minAmongMax = tm.lastKey();
            for(int winst =1; winst+wsize-1<n;winst++){
                remove(tm,arr,winst-1);
                add(tm,arr,winst);
                minAmongMax=Math.min(minAmongMax, tm.lastKey());
            }
            System.out.println(minAmongMax);
        }
    }
    private static void add(TreeMap<Integer, Integer> tm, int[] arr, int i){
        int cnt = tm.getOrDefault(arr[i],0);
        tm.put(arr[i], cnt+1);
    }
    private static void remove(TreeMap<Integer, Integer> tm, int[] arr, int i){
        int cnt = tm.get(arr[i]);
        if(cnt==1){
            tm.remove(arr[i]);
        }
        else{
            tm.put(arr[i], cnt-1);
        }
    }
}