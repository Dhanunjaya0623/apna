package Strings;
import java.util.*;
public class Countlowercasestring {
    public static int count(String str){
        int count=0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            
             if(Character.isLowerCase(ch)){
                   count++;
             }
        }
        return count;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        System.out.print(count(str));
    }
}
