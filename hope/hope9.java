import java.util.*;
public class hope9{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        int N=sc.nextInt();
        int E=sc.nextInt();
        int leader[] = new int[N+1];
        for(int node=1;node<=N;node++){
            leader[node]=node;
        }
        for(int edge=0;edge<E;edge++){
            int left=sc.nextInt();
            int right=sc.nextInt();
            join(left,right,leader);
        }
        for(int node=1; node<=N; node++){
            System.out.print(find(node,leader) +" ");
        }
    }
    public static void join(int left, int right, int[] leader){
            int leftldr = find(left, leader);
            int rightldr = find(right, leader);
            if(leftldr!=rightldr){
                leader[rightldr]=leftldr;
            }
    }
    public static int find(int node, int leader[]){
        if(leader[node] ==node){
            return node;
        }
        leader[node] = find(leader[node] , leader);
        return leader[node];
    }
}