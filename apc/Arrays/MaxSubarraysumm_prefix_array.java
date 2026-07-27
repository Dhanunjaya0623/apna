package Arrays;
import java.util.*;
public class MaxSubarraysumm_prefix_array {
    public static void maxsubarr(int numbers[]){
        int maxsum=Integer.MIN_VALUE;
        int prefix[]=new int[numbers.length];
        prefix[0]=numbers[0];
       for(int i=1;i<numbers.length;i++){
        prefix[i]=prefix[i-1]+numbers[i];
       }
        for(int i=0;i<=numbers.length;i++){
            int start=i;
            for(int j=i;j<numbers.length;j++){
                int end=j;
                int sumofsubarr=0;
                //sumof the subarrays using prefix array
                sumofsubarr=(start==0)?prefix[end]:prefix[end]-prefix[start-1];
             /*    for(int k=start;k<=end;k++){
                     sumofsubarr+=numbers[k];
                }*/
                System.out.println(sumofsubarr);
                //maximum of subarrays sum
                  if(maxsum<sumofsubarr){
                    maxsum=sumofsubarr;
                  }
                    


            }
            System.out.println();
        }
        System.out.println("maximum of subarrays sum"+"="+maxsum);
    }
    public static void main(String[]args){
        int numbers[]={10,20,30,40,50};
        maxsubarr( numbers);
    }
}
