package day2;
import java.util.*;
public class arraycopy {
    public static void main(String[] args) {
        int[] a ={ 10,20,30,40};
        int[] b ={ 0,0,0,0};
        System.arraycopy(a, 1, b, 0, 2);
        System.out.print(Arrays.toString(b));
    }
}
