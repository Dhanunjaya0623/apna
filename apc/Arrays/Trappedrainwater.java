package Arrays;
import java.util.*;
public class Trappedrainwater {
    public static int Trappedwater(int height[]){
        int barwidth=1;
        int n=height.length;
           int leftmax[]=new int[n];
           int rightmax[]=new int[n];
           //calculate leftboundary max
           leftmax[0]=height[0];
           for(int i=1;i<height.length;i++){
            leftmax[i]= Math.max(leftmax[i-1],height[i]);
           }
           //calculate rightboundary max
           rightmax[n-1]=height[n-1];
           for(int i=n-2;i>=0;i--){
            rightmax[i]= Math.max(rightmax[i+1],height[i]);
           }
           //calculate water level here height[imeans bar height]
           int waterlevel=0;
           int trappedwater=0;
           for(int i=0;i<n;i++){
            waterlevel=Math.min(leftmax[i],rightmax[i]);
         trappedwater+=(waterlevel-height[i])*barwidth;
           }
           //calculate trappeedwater
           return trappedwater;
    }
    public static void main(String[]args){
        int height[]={4,2,0,6,3,2,5};
System.out.print(Trappedwater(height));
    }
}
