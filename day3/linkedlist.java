package day3;
import java.util.*;
public class linkedlist {
    public static void main(String[] args) {
    List<Integer> a = new LinkedList<>();
    a.add(10);
    a.add(20);
    System.out.println(a.add(30));
    a.add(0,30);
    System.out.println(a.get(0));
    a.set(1,70);
    System.out.println(a.lastIndexOf(30));
    System.out.println(a.size());
    a.addFirst(100);
    a.addLast(90);
    a.retainAll(Arrays.asList(100,20,30));
    System.out.println(a);
}
}