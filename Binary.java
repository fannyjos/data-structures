import java.util.*;
public class Binary{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int base=sc.nextInt();
        toBinary(num,base);
    }   
    private static void toBinary(int num, int base)
    {
        if(num==0)
        {
            return;
        }
        toBinary(num/base, base);
        System.out.print(num%base);
    }
}