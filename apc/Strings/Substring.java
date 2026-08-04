package Strings;
import java.util.*;
public class Substring {
    public static String substring(String str,int si,int ed){
        String substr="";
        for(int i=si;i<ed;i++){
            substr+=str.charAt(i);
        }
        return substr;
    }
    public static void main(String[]args){
        String str="helloworld";
        String str2="helloworld";
        if(str.equals(str2)){
            System.out.print("equal");
        }else{
            System.out.print("not equal");
        }
      //  System.out.print(str.substring(3,6));
       // System.out.print(substring( str,3,6));
    }
}
