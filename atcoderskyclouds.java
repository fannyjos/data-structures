import java.util.*;
public class atcoderskyclouds{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long dp[][] = new long[2001][2001];
        int[] u = new int[n];
        int[] d = new int[n];
        int[] l = new int[n];
        int[] r = new int[n];
        for(int i=0;i<n;i++){
            u[i] = sc.nextInt();
            d[i] = sc.nextInt();
            l[i] = sc.nextInt();
            r[i] = sc.nextInt();
            u[i]--;
            l[i]--;
            dp[u[i]][l[i]]++;
            dp[d[i]][r[i]]++;
            dp[u[i]][r[i]]--;
            dp[d[i]][l[i]]--;
        }
        for(int i=0;i<2001;i++){
            for(int j=1;j<2001;j++){
                dp[i][j] = dp[i][j]+dp[i][j-1];
            }
        }
        for(int i=1;i<2001;i++){
            for(int j=0;j<2001;j++){
                dp[i][j] = dp[i][j]+dp[i-1][j];
            }
        }
        
        long dpp[][] = new long[2001][2001];
        int zc=0;
        for(int i=1;i<2001;i++){
            for(int j=1;j<2001;j++){
                if(dp[i-1][j-1]==1){
                dpp[i][j] = dpp[i-1][j]+dpp[i][j-1]+1 -dpp[i-1][j-1];
                }
                else if(dp[i-1][j-1]==0){
                    zc++;
                }
                else{
                    dpp[i][j] = dpp[i-1][j] + dpp[i][j-1] -dpp[i-1][j-1];
                }
            }
        }
        for(int i=0;i<n;i++){
            System.out.println(zc+dpp[d[i]][r[i]]-dpp[u[i]][r[i]]-dpp[d[i]][l[i]]+dpp[u[i]][l[i]]);
        }
    }
}