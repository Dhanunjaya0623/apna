package Strings;
import java.util.*;
public class basic {
    public static void acces(String str){
        for(int i=0;i<str.length();i++){
                System.out.print(str.charAt(i));
        }
    }
    public static void main(String[]args){
        //defination 2 types
        String str="abc";
        String str1=new String("123");

        //input
        Scanner sc=new Scanner(System.in);
        String name=sc.nextLine();//print entire string after space also,where as next()prints string until space
        //output
         String name1="sari dhanu";
         System.out.print(name1);
         //string concatenation
         String firstname="dhanun";
         String lastname="jaya";
         String fullname=firstname+lastname;
         System.out.println(fullname);

         acces("dhanunjaya");

    }
}
