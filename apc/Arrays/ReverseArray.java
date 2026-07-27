package Arrays;
import java.util.*;
public class ReverseArray {
    public static void rA(int numbers[]){
        int i=0;//first index
        int j=numbers.length-1;//last element

        while(i<j){
            int temp=numbers[i];
            numbers[i]=numbers[j];
            numbers[j]=temp;
            i++;
            j--;
        }
    }
    public static void main(String[]args){
        int numbers[]={12,5,6,7,4};
        rA( numbers);
        //print after reversing
        for(int i=0;i<numbers.length;i++){
            System.out.print(numbers[i]+" ");
        }
        System.out.println();
    }
}
