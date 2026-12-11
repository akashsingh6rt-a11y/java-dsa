package day2;
import java.util.Arrays;
public class builtbinary {
    public static void main(String[] args) {
        int[] a={10,20,30,40,50};
        int index = Arrays.binarySearch(a,20);
        System.out.println(index);
    }
}
