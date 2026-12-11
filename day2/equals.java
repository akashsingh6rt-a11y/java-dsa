package day2;

import java.util.Arrays;

public class equals {
    public static void main(String[] args) {
        /* equals returns true or false : int[] a = {10,20,30};
        int[] b ={10,20,30};
        System.out.println(Arrays.equals(a,b)); */
        /* compare returns 1 , 0 , -1 depending on the arrays :
        int[] a = {10,20,330};
        int[] b = { 10,20,330};
        System.out.println(Arrays.compare(a,b));
        */
       int[] a = {10,20,30};
       int[] b ={10,99,30};
       System.out.println(Arrays.mismatch(a,b));
        //will print the position of the first mismatch occurance
    }
}
