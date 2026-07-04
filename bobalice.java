import java.util.*;
public class bobalice{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int t = sc.nextInt();
		while(t-->0) {
			int N = sc.nextInt();
			int[] arr = new int[N];
			for(int i = 0; i < N; i++) {
				arr[i] = sc.nextInt();
			}
			System.out.println((arr[0]==0 && arr[N-1]==0)?"Bob":"Alice");
			
		}
	}
}