package Strings;
import java.util.*;
public class Shortestpath {
    public static float getshortest(String path){
        int x1=0,y1=0;
        for(int i=0;i<path.length();i++){
            int dir=path.charAt(i);
            if(dir=='N'){
              y1++;
            }else if(dir=='S'){
                y1--;
            }else if(dir=='E'){
                x1++;
            }else if(dir=='W'){
                 x1--;
            }
        }
        int X2=x1*x1;//root of x1-x square since x and y is 0
        int Y2=y1*y1;
        return (float)Math.sqrt(X2+Y2);
    }
    public static void main(String[]args){
        String path="WNEENESENNN";
        System.out.print(getshortest(path));
    }
}
