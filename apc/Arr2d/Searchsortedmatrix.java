package Arr2d;
import java.util.*;
public class Searchsortedmatrix {
    public static boolean staircasesearch(int matrix[][],int key){
        int row=0;
        int col=matrix.length-1;
        while(row<matrix.length && col>=0){
            if(key==matrix[row][col]){
                System.out.print("("+row+","+col+")");
                return true;
            }
            else if(key>matrix[row][col]){
                row++;
            }else{
                col--;
            }
        }
        return false;
    }
    public static void main(String[]args){
        int matrix[][]={{10,20,30,40},
                        {15,25,35,45},
                        {27,29,37,48},
                        {32,33,39,50}};
        System.out.print(staircasesearch( matrix,50));
    }
}
