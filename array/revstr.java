import java.util.*;
public class revstr
{
    public static void main()
    {
        Scanner sc= new Scanner(System.in);
        String s= sc.nextLine();
        String rev="";
        for(int i=s.length()-1;i>=0;i--)
        {
            rev+=s.charAt(i);
        }
        System.out.println(rev);
        if(s.equals(rev))
        {
            System.out.println("palindrome");
        }
        else
        {
            System.out.println("not palindrome");
        }
    }
}