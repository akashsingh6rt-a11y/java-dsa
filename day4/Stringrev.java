package day4;
import java.util.*;
public class Stringrev {
     public static void main(String[] args) {
        // String s="hello";
        // String result = "";
        // for(int i =s.length()-1;i>=0;i--){
        //     result+=s.charAt(i);
        // }
        // System.out.println(result);

        //two pointer approach:
        String s="gopal";
        char[] ch= s.toCharArray();
        int i = 0, j = s.length()-1;
        while(i<j){
            char temp = ch[j];
            ch[j]=ch[i];
            ch[i]=temp;
            j--;
            i++;

        }
        System.out.println(Arrays.toString(ch));
        System.out.println(String.valueOf(ch));

     }





}
