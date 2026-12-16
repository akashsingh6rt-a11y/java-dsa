package day7;
import java.util.*;
public class removedupli {
    static String removeDuplicates(String text){
     Stack<Character> s = new Stack<>();
     for(char ch : text.toCharArray()){
        if(!s.isEmpty() && s.peek() == ch) s.pop();
        else s.push(ch);
        System.out.println("s=" +s);
        System.out.println("s=" +ch);
        System.err.println("---------");

     }
     StringBuilder ans = new StringBuilder();
     for(char ch:s) ans.append(ch);
     return s.toString();
    }
    public static void main(String[] args) {
        System.out.println(removeDuplicates("pdaass"));
    }
    
}
