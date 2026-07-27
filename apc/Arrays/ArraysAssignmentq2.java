package Arrays;
import java.util.*;
public class ArraysAssignmentq2 {
    public static int returnindex(int numbers[],int target){
        int start=0;
        int end=numbers.length-1;

        while(start<=end){
            int mid=(start+end)/2;
            if(numbers[mid]==target){
                return mid;
            }
            //left half sorted
            if(numbers[start]<=numbers[mid]){
            if(target<numbers[mid] && target>=numbers[start]){
                
                end=mid-1;
            }else{
                start=mid+1;
            }
        }
        //right half sorted
    else{
            if(target>numbers[mid] && target<=numbers[end]){
                start=mid+1;
            }else{
                end=mid-1;
            }
        }
        
}
return -1;
    }

    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int numbers[]=new int[n];
        int target=30;
        for(int i=0;i<numbers.length;i++){
            numbers[i]=sc.nextInt();
        }
        System.out.print(returnindex(numbers,target));
    }
}
