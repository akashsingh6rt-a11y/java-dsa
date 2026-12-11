package day2;
import java.util.Arrays;
public class fill {
    public static void main(String[] args) {
      /*    int[] a = new int[4];
        Arrays.fill(a,7);
        System.out.println(Arrays.toStringg(a)); */
        int[] a = {10,20,30,40};
        Arrays.fill(a,1,3,0);
        System.out.print(Arrays.toString(a));
    }
}

