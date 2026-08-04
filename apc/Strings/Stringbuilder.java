package Strings;
import java.util.*;
public class Stringbuilder {
    public static void main(String []args){
        String str = new String("");
        for(char ch='a';ch<='z';ch++){
            str+=ch;
        }
        System.out.println(str);//prints a to z//O(n2)timecomplexity

        //above string datatype stores values of varible in heap string pool with some address,so that variable points value of it when prints or calls.In above each time while store character to str,it makes cop of previous value seperately in the heappool,and then points,so timecomplexty increases
        /*where as string buider modifies or updates a string without making a copy each time,so times complexity and space complexity is less */
         /*to convert stringbuider to string - we use-  sb.toString()   here sb is stringbuider variable*/

        StringBuilder sb= new StringBuilder ("");
        for(char ch='a';ch<='z';ch++){
            sb.append(ch);
        }
        System.out.println(sb);//prints a to z//O(n)timecomplexity
        System.out.print(sb.length());//prints 26 no of letters
    }
}
