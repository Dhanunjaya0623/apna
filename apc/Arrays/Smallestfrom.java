package Arrays;
import java.util.*;
public class Smallestfrom {
    public static int getsmallest(int numbers[]){
    int smallest=Integer.MAX_VALUE;// +INFINITY WHich is already availablein utility packages
        for(int i=0;i<numbers.length;i++){
            if(smallest>numbers[i]){
                smallest=numbers[i];
            }
        }
        return smallest;
    }
    public static void main(String[]args){
        
         int numbers[]={10,56,79,43,9};
System.out.print(getsmallest(numbers));
    }
}
