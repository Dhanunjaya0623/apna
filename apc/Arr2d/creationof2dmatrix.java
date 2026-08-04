package Arr2d;
import java.util.*;
public class creationof2dmatrix {

    //search element index function
    //brute force approach
    public static boolean search(int matrix[][],int key){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
                if(key==matrix[i][j]){
                    System.out.print("("+ i+","+j+")");
                    return true;
                }
            }
        }
        return false;
    }
    
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int matrix[][]=new int[3][3];
        int n=matrix.length;
        int m=matrix[0].length;
        //input
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        //print-output
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(matrix[i][j]);
            }
              System.out.println();
        }
        search( matrix,9);
    } 
}
