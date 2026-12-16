package day7;
import java.util.*;
public class revstringstack {
    static String reverse(String text){
      Stack<Character> s =new Stack<>();
      for(char c : text.toCharArray()) s.push(c);
      StringBuilder ans = new StringBuilder();
      while(!s.isEmpty()) ans.append(s.pop());
      return ans.toString();

    }
    static String reverse(int[] nums){
        Stack<Integer> s2 = new Stack<>();
        for(int num: nums){
            s2.push(num);

        }
        StringBuilder a=new StringBuilder();
        while(!s2.isEmpty()){
            a.append(s2.pop());
            if(!s2.isEmpty()){
                a.append(" ");
            }
        }
        return a.toString();

    }
    public static void main(String[] args) {
        System.out.println(reverse("Hello"));
        int[] k = {1,2,3,4,5};
        System.out.println(reverse(k));
    }
}
