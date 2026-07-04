import java.util.*;
public class justpay2_FactoryMaintenanceScheduling{
  public static void main(){
        Scanner sc = new Scanner(System.in);
        int total = sc.nextInt();
        if(total==0){
            return;
        }
        int m= sc.nextInt();
        int arrp[] = new int[m];
        int rest[] = new int[m];
        int totalprod = 0, days=0;
    for(int i=0;i<m;i++){
            arrp[i]= sc.nextInt();
            totalprod += arrp[i];
        }
    PriorityQueue<int[]> heap = new PriorityQueue<>((a,b)->a[0]-b[0]);
    for(int i = 0; i<m;i++){
            rest[i] = sc.nextInt();
            heap.add(new int[] {rest[i]+1,i});
        }
        while(totalprod<total){
            int nxt[] = heap.poll();
            int currday = nxt[0];
            int machineidx = nxt[1];
            totalprod+=arrp[machineidx];
            days=currday;
            heap.add(new int[] {currday+rest[machineidx],machineidx});
    }
    System.out.println(days);
    }
}