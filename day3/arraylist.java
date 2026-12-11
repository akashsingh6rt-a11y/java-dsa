package day3;
import java.util.*;
public class arraylist {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();
        ArrayList<Integer> b = new ArrayList<>();
        a.add(10);
        a.add(20);
        System.out.println(a.add(30));
        a.add(0,40);
        a.set(1,60);
        a.remove(Integer.valueOf(40));
        a.retainAll(Arrays.asList(20,30));
        System.out.println(a);
         System.out.println(a.contains(40));
         System.out.println(a.size());
      //  a.removeAll(a); and a.clear() same
        b.addAll(a);
        System.out.println(b);

    }



}
