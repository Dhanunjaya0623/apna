package Strings;

import java.util.Arrays;

public class Anagram {
    public static boolean anagram(String str1,String str2){
        str1 = str1.toLowerCase();
str2 = str2.toLowerCase();
        char arr1[]=str1.toCharArray();
        char arr2[]=str2.toCharArray();
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        
        if(arr1.length==arr2.length && Arrays.toString(arr1).equals(Arrays.toString(arr2))){
            return true;
        }
    

        return false;
    }
    public static void main(String[]args){
        String str1="race";
        String str2="care";
        System.out.print(anagram( str1,str2));
    }
}
