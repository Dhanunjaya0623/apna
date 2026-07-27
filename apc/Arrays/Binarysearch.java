package Arrays;
import java.util.*;
public class Binarysearch{
    public static int bs(int numbers[],int key){
        int start=0,end=numbers.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(numbers[mid]==key){
                return mid;
            }
            if(numbers[mid]>key){
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        return -1;
    }
    public static void main(String[]args){
        int numbers[]={2,3,4,5,6,7};
        int key=6;
        System.out.print(bs( numbers, key));
    }
}
 
