package Arrays;
import java.util.*;
public class  maxofsubarraysum_using_kadanes{
    public static void kadanes(int numbers[]){
        int currentsum=0;
        int maxsum=Integer.MIN_VALUE;
        for(int i=0;i<numbers.length;i++){
            currentsum+=numbers[i];
            if(currentsum<0){
                currentsum=0;
            }
            if(maxsum<currentsum){
                maxsum=currentsum;
            }
        }
        System.out.println(maxsum);
    }
    public static void main(String[]args){
//int numbers[]={10,20,30,40,50};
int numbers[]={-10,-20,30,40,50};

        kadanes( numbers);
    }
}
