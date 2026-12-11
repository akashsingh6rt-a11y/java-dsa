package day2;
import java.util.Arrays;
public class setall {
    public static void main(String[] args)
    {
    int[] a = new int[5];
    Arrays.setAll(a, i ->(i+8) * 10);
    System.out.println(Arrays.toString(a));
}
}