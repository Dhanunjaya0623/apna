package Arrays;
import java.util.*;
public class Triplets {
    public static void triplets(int numbers[]){
    
       for(int i=0;i<numbers.length;i++){
        for(int j=i+1;j<numbers.length;j++){
            for(int k=j+1;k<numbers.length;k++){
                if(numbers[i]+numbers[j]+numbers[k]==0){
                    System.out.println(numbers[i]+" "+numbers[j]+" "+numbers[k]);
                }
            }
        }
       }
    }
    public static void main(String[]args){
        int numbers[]={-1, 0,  1, 2, -1, -4};
        triplets(numbers);
    }
}
