import java.util.*;
public class jobfirstsearch{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        PriorityQueue<int[]> qa = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        PriorityQueue<int[]> qt = new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
        for(int i=0;i<n;i++){
            int arr[] = new int[2];
            arr[0]=sc.nextInt();
            arr[1]=sc.nextInt();
            qa.add(arr);
            if(arr[0]==0){
                qt.add(arr);
            }
        }
        while(!qt.isEmpty()){
            int[] qn = qt.poll();
            
        }
    }
}