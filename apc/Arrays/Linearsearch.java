import java.util.*;
public class Linearsearch{
    public static int lsearch(int numbers[],int key ){
        for(int i=0;i<numbers.length;i++){
            if(numbers[i]==key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[]args){
        int numbers[]={10,20,30,40,50};
        int key=35;
        int index=lsearch(numbers, key );
        if(index==-1)
  System.out.print("no element found");
  else
    System.out.print("element found at "+index);
  
    }
}
