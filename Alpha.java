import java.util.*;
public class Alpha{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int flag=0;
        for(int i=0;i<str.length();i++)
        {
            char ch=str.charAt(i);
            flag=flag|(1<<(ch-'a'));
        }
        if(flag==((1<<26)-1)){
            System.out.println("yes");
        }
        else
        {
            System.out.println("no");
        }
        System.out.println();
    }
}