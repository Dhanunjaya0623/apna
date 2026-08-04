package BasicSorting;
import java.util.Arrays;
import java.util.Collections;
public class Inbuiltsort {
    public static void main(String[]args){
    //Integer arr[]={5,4,1,3,2};
    int arr[]={5,4,1,3,2};
    //ASCENDING ORDER
        //Arrays.sort(arr);//uses int datype
      //  Arrays.sort(arr,0,3);//sorts 0th index to 2nd index//uses int dTYPE
    //DESCENDING ORDER
        //Arrays.sort(arr,Collections.reverseOrder());//collections uses arr of type INTEGER
     //     Arrays.sort(arr,0,3,Collections.reverseOrder());//collections uses arr of type INTEGER//sorts 0th index to 2nd index IN DECREASING ORDER
     Arrays.sort(arr,1,4);
        for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]);
    }
}
}
