import java.util.*;;
public class bitwise{
    public static void main(){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int r=sc.nextInt();
        String onesbit="";
        String zerosbit="";
        int m=0;
        for(int i=s.length()-1;i>=0;i--){
            if(((r>>m)& 1)==1){
                onesbit=s.charAt(i)+onesbit;
            }
            else{
                zerosbit=s.charAt(i)+zerosbit;
            }
            m=m+1;
        }
        System.out.println(onesbit);
        System.out.println(zerosbit);
    }
}
//umbrella
//21
//10101/
//00010101
//0-umbel 1-rla
