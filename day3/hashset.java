package day3;
import java.util.*;
public class hashset {
    public static void main(String[] args) {
        HashSet<Integer> b = new HashSet<>(); //set ignores duplicates, random storage, doesnt  have index
        b.add(10);
        b.add(20);
        b.add(30);
        b.add(40);
        b.add(null);
        System.out.println(b);


    }
}
