package Arrays;
import java.util.*;
//subarray means continous part of the array
public class Subarray {
    
    public static void subarr(int numbers[]){
        int totalsub=0;
        
        for(int i=0;i<numbers.length;i++){
                int start=i;
                for(int j=i;j<numbers.length;j++){
                    int end=j;
                int sofsub=0;
                for(int k=start;k<=end;k++){
                    System.out.print(numbers[k]);
                    sofsub+=numbers[k];
                  //  System.out.println("sumofsubarrays"+sofsub);
                    
                }
                totalsub++;
                System.out.println("\nsumofsubarrays"+sofsub);
                System.out.println();
            }
          
              System.out.println();
        }
        
          System.out.println("totalsubarrays"+totalsub);
    }
    public static void main(String[]args){
        int numbers[]={12,5,6,7,4};
        subarr( numbers);
    }
}
