import java.util.*;
public class CatSum {
             public static void main() {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();
            int[] arr = new int[n+1];
            int[] pos = new int[n+1];
            int[] larr = new int[n+1];
            int[] rarr = new int[n+1];
            long[] dist = new long[n+1];

            for (int i=1;i<=n; i++) {
                arr[i] = sc.nextInt();
                pos[arr[i]] = i;
            }
            Stack<Integer> st = new Stack<>();
            for (int i=1;i<=n; i++) {
                while (!st.isEmpty() && st.peek() < arr[i]) 
                {
                    st.pop();
                   }
                if (st.isEmpty()) 
                {
                    larr[arr[i]] = arr[i];
                   }
                else 
                {
                   larr[arr[i]] = st.peek();
                   }
                st.push(arr[i]);
            }
            st.clear();

            for (int i = n; i >= 1; i--) {
                while (!st.isEmpty() && st.peek() < arr[i]) 
                    st.pop();
                if (st.isEmpty()){
                    rarr[arr[i]] = arr[i];
               }
                else {
                rarr[arr[i]] = st.peek();
               }
                st.push(arr[i]);
            }

            for (int towht = n-1; towht >= 1; towht--) {
                int smax = n+n;

                if (larr[towht] != towht)
                    smax = Math.min(smax, larr[towht]);

                if (rarr[towht] != towht)
                    smax = Math.min(smax, rarr[towht]);

                dist[towht] = dist[smax] + Math.abs(pos[smax] - pos[towht]);
            }

            long ans = 0;
            for (long d : dist) ans = Math.max(ans, d);

            System.out.println(ans);
        }
    }