import java.util.*;
public class builder//multile threads can be accessed
{
    public static void main()
    {
        StringBuilder sb= new StringBuilder("ABC");
        System.out.println(sb);
        sb.append("DEF");//cant use concat here
        System.out.println(sb);//here we not assigning to any varible, string buffer is mutable
        StringBuilder s5= new StringBuilder("abc");
        StringBuilder s6= new StringBuilder("abc");
        System.out.println(s5==s6);//refering address, false
        System.out.println(s5.equals(s6));//address, false
        StringBuilder s7= new StringBuilder("Hello");
        s7.insert(1,"ABC");
        System.out.println(s7);//HABCello
        StringBuilder s8= new StringBuilder("Hello");
        s8.replace(1,3,"Java");//starting and ending index
        System.out.println(s8);//HJavalo
        StringBuilder s9= new StringBuilder("Hello");
        s9.delete(1,3);
        System.out.println(s9);//hlo
        StringBuilder s10= new StringBuilder("Hello");
        s10.reverse();
        System.out.println(s10);
    }
}