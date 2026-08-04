package Arr2d;
import java.util.*;
public class Transpose {
   public static void transpose(int matrix[][]){
        for(int i=0;i<matrix[0].length;i++){
            for(int j=0;j<matrix.length;j++){
                System.out.print(matrix[j][i]);
            }
            System.out.println();
        }
    }
   /*  public class Solution {

    public static void main(String[] args) {

        int row = 2, column = 3;

        int[][] matrix = {
            {2, 3, 7},
            {5, 6, 7}
        };

        // Display original matrix
        printMatrix(matrix);

        // Transpose the matrix
        int[][] transpose = new int[column][row];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }

        // Print the transposed matrix
        printMatrix(transpose);
    }

    public static void printMatrix(int[][] matrix) {
        System.out.println("The matrix is:");

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}*/
    public static void main(String[]args){
        int matrix[][]={{1,2,3},
                       {4,5,6}
                          };
      /*   int n=matrix.length;
        int m=matrix[0].length;
        int tanspose[][]=new int[m][n];
        System.out.print()*/
       transpose(matrix);                 
}
}
