package BasicSorting;
import java.util.*;
public class Countingsort {
    public static void countsort(int arr[]){
        //creationof count or frequency array
        
        int largest=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            largest=Math.max(largest,arr[i]);
        }
        int count[]=new int[largest+1];
        //calculate frequency of each element fromthe original array
        for(int i=0;i<arr.length;i++){
            count[arr[i]]++;
        }
        //calaculate countedsort of original array//sorted array
         int  j=0;
        for(int i=0;i<count.length;i++){
            while(count[i]>0){
                arr[j]=i;
                j++;
                count[i]--;
            }
        }
    }
    public static void printarr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
        System.out.println();
    }
    public static void main(String[]args){
//calculate frequency of each element fromthe original array
            int arr[]={1,4,1,3,2,4,3,7};
                countsort(arr);
            printarr(arr);
    }
}
