import java.util.*;
import java.util.ArrayList;
public class array
{
    public static void main()
    {
        ArrayList<Integer> al= new ArrayList<>();
        al.add(5);
        al.add(6);
        al.add(8);
        al.add(61);
        al.add(62);
        al.set(2,111);
        al.remove(3);
        al.add(1,10);
        System.out.println(al); //[5, 10, 6, 111, 62]
}
}