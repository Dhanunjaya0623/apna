package BasicSorting;
import java.util.*;
public class Bubblesort{
    public static void bubblesort(int arr[]){
        //outer loop tell number of turns required tosort -n-1 turns
        int nofturn=0;
        for(int turn=0;turn<arr.length-1;turn++){
            //innerloop tells until which element swap takes place where iterator stops in each turn
            int swap=0;
            for(int j=0;j<arr.length-1-turn;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                    swap++;
                }
                
            }
            nofturn++;
        }
        System.out.println(nofturn);
        
    }
    public static void printarr(int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
        System.out.println();
    }
    public static void main(String[]args){
        int arr[]={5,4,1,3,2};
        bubblesort(arr);
        printarr(arr);
    }
}