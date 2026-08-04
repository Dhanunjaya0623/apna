package Arr2d;
import java.util.*;
public class Spiralmatrix {
    public static void spiral(int matrix[][]){
        int startrow=0;
        int endrow=matrix.length-1;
        int startcol=0;
        int endcol=matrix[0].length-1;
        while(startrow<=endrow && startcol<=endcol){
            //top
            for(int j=startcol;j<=endcol;j++){
                System.out.print(matrix[startrow][j]);
            }
            //right
            for(int j=startrow+1;j<=endrow;j++){
                System.out.print(matrix[j][endcol]);
            }
            //bottom
            for(int j=endcol-1;j>=startcol;j--){
                if(startrow==endrow){
                    break;
                }
                System.out.print(matrix[endrow][j]);
            }
            //left
            for(int j=endrow-1;j>=startrow+1;j--){
                if(startcol==endcol){
                    break;
                }
                System.out.print(matrix[j][startcol]);
            }
            startrow++;
            startcol++;
            endrow--;
            endcol--;
        }
    }
 public static  void main(String[]args){
    int matrix[][]={{1,2,3,4,5},
                    {6,7,8,9,10},
                    {11,12,13,14,15},
                    {16,17,18,19,20},
                    {21,22,23,24,25}};
 spiral(matrix);
                    }


}
