package Arr2d;
import java.util.*;
public class Sumof2row {
    public static int sumof2rowinarr(int matrix[][]){
        int row=1;//second row
        int col=0;
        int sum=0;
            for(int j=col;j<matrix[0].length;j++){
                 sum+=matrix[row][j];
            }
        
        return sum;
    }
    public static void main(String[]args){
        int matrix[][]={ {1,4,9},{11,4,3},{2,2,3} };
        System.out.print(sumof2rowinarr(matrix));
    }
}
