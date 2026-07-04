import java.util.*;
public class anagram
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        String s1= sc.nextLine();
        String s2= sc.nextLine();
        String s3="";
        String s4="";
        int min1=0, min2=0;
        for(int i=0;i<s1.length();i++)
        {
            int r= (int) s1.charAt(i);
            min1=Math.min(r,min1);
            s3+=(char) min1;
        }
        System.out.print(s3);
        for(int i=0;i<s2.length();i++)
        {
            int r= (int) s2.charAt(i);
            min1=Math.min(r,min1);
            s4+=(char) min1;
        }
        if(s3.equals(s4))
        {
            System.out.println("anagram");
        }
        else
        {
            System.out.println("not an anagram");
        }
    }
}