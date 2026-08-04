package Strings;
import java.util.*;
public class Largeststring {
    //largest based on lexographical-means first letterof string which is greater is largest
    public static void main(String[]args){
        String fruits[]={"apple","mango","banana"};
        String largest=fruits[0];
          for(int i=1;i<fruits.length;i++){
            if(largest.compareTo(fruits[i])<0){
                largest=fruits[i];
            }
          }
          System.out.print(largest);
    }
}
