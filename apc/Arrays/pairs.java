package Arrays;
import java.util.*;
public class pairs {
    public static void printpairs(int number[]){
        //totalpairs
        int tp=0;
        //outerloop
        for(int i=0;i<number.length;i++){
            int current=number[i];
            for(int j=i+1;j<number.length;j++){
                System.out.print("("+current+","+number[j]+")");
                tp++;
            }
            System.out.println();
        }
        System.out.print("totalpairs"+tp);
    }
public static void main(String[]args){
    int number[]={10,20,30,40,50};
    printpairs( number);

}
}
