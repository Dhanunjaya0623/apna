package Arr2d;
import java.util.*;
public class optimizedDiagonalsum {
    public static int diagonalsum(int matrix[][]){
        int sum=0;
        for(int i=0;i<matrix.length;i++){
            //primary digonalsum
            sum+=matrix[i][i];
            //secondary ds
          if(i!=matrix.length-1-i)  //oddlength cases
            sum+=matrix[i][matrix.length-1-i];
        }
return sum;
    }
    public static void main(String[]args){
         int matrix[][]={{1,2,3,4,5},
                    {6,7,8,9,10},
                    {11,12,13,14,15},
                    {16,17,18,19,20},
                    {21,22,23,24,25}};
                   System.out.print(diagonalsum( matrix));
    }
}
