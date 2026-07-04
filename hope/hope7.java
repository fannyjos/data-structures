import java.util.*;
public class hope7{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int n=str.length();
        char arr[] =str.toCharArray();
        int prev=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]=='-'){
                if(prev==-1){
                    prev=i;
                }
                else{
                    rev(arr,prev+1,i-1);
                    prev=i;
                }
            }
        }
        System.out.println(new String(arr));
    }
    public static void rev(char arr[], int i, int j){
        while(i<j){
            char temp= arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
    }
}