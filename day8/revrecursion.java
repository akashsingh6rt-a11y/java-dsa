package day8;

public class revrecursion {
    static void reverse(int[] x, int i ){
       if(i<0) return;
       System.out.println(x[i] + " ");
       reverse(x,i-1);
    }
    public static void main(String[] args) {
        int[] arr = {10,20,1201,201213432};
        reverse(arr, arr.length-1);
    }
}
