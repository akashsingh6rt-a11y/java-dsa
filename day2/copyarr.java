package day2;
import java.util.*;
public class copyarr {
    public static void main(String[] args){
        /* 
        int[] a ={ 10,20,30};
        int[] b = Arrays.copyOf(a,5);
        System.out.println(Arrays.toString(b));
         */
        int[] a = { 10,20,30,40,50};
        int[] b = Arrays.copyOfRange(a,1,4); // array, from  , to 
        System.out.println(Arrays.toString(b));
        //System is a class , out is a variable and println is the method used to print something 
    }
}
