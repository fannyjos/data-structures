import java.util.Scanner;

public class BlackboardGame {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		for(int i=0; i<n;i++)
		{
			int totalplays = sc.nextInt();
			if(totalplays%4 != 0) {
				System.out.println("Alice");
			}
			else {
				System.out.println("Bob");
			}
		}
	}

}
