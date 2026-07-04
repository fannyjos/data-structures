import java.util.*;
public class codeforces {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t -- > 0) {
            long s = sc.nextLong();
            long k = sc.nextLong();
            long m = sc.nextLong();
            long div = m/k;
            long mod = m%k;
            long sand;
            if (div%2 == 0) {
                sand = s;
            } else {
                sand = Math.min(s, k);
            }
            if (mod == 0) {
                System.out.println(sand);
            } else {
                long ans = Math.max(0L, sand-mod);
                System.out.println(ans);
            }
        }
       
        }
    }