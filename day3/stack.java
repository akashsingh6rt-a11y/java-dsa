package day3;
import java.util.*;
public class stack {
    public static void main(String[] args) {
        Stack<Integer> a = new Stack<>();
        a.push(10);
        a.push(20);
        a.push(30);
        System.out.println(a.peek());
        System.err.println(a.empty());
        //a.pop();
        System.out.println(a.search(10));
        System.out.println(a.size());
        System.out.println(a.isEmpty());
        //a.clear();
        System.out.println(a.contains(10));



    }



}
