package day2;
import java.util.*;
public class streamsum {
    public static void main(String[] args) {
        int[] a = { 10,20,304,3,5,7,11};
        // int sum = Arrays.stream(a).sum(); convert the array into a stream and then sum it up 
        //int min = Arrays.stream(a).min().orElse(0); conver the array into a stream and check for min 
        //int max =Arrays.stream(a).max().orElse(0);
        //double avg=Arrays.stream(a).average().orElse(0);
       // int[] even = Arrays.stream(a).filter(x -> x%2 == 0).toArray();
        long count = Arrays.stream(a).filter(x -> x%2 != 0).count();
 
       System.out.println(count);

    }
}
