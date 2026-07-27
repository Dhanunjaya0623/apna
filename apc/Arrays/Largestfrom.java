package Arrays;
import java.util.*;
public class Largestfrom {
    public static int getlargest(int numbers[]){
        int largest=Integer.MIN_VALUE;// -INFINITY WHich is already availablein utility packages
        for(int i=0;i<numbers.length;i++){
            if(largest<numbers[i]){
                largest=numbers[i];
            }
        }
        return largest;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int numbers[]=new int[n] ;
        for(int i=0;i<numbers.length;i++){
            numbers[i]=sc.nextInt();
        }
System.out.print(getlargest(numbers));
    }
}
