import java.util.*;
public class CapacityOfBus
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int v=sc.nextInt();
        int ways=0;
        int[] arr=new int[v];
        for(int i=0;i<v;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int ctr=1;ctr<(1<<v);ctr++)
        {
            int currto=0;
            for(int shift=0;shift<v;shift++)
            {
                if((ctr&(1<<shift))!=0){
                    currto+=arr[shift];
                }
            }
            if(currto==n){
                ways++;
            }
        }
        System.out.println(ways);
    }
}