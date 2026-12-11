package day3;
import java.util.*;
public class vector {
    public static void main(String[] args) {
        Vector<Integer> a = new Vector<>();
        a.add(10);
        a.add(1,20);
        a.add(40);
        a.add(260);
        System.out.println(a.get(0));
        a.remove(0);
        a.set(0,20);
        System.out.println(a.capacity());
        System.out.println(a);
        





    }



}
