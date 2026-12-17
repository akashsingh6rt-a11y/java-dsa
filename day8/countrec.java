package day8;

public class countrec {

    static int count(int[] a, int i , int target){
        if  (i==a.length) return 0;
        int found =0;
        if(a[i]==target) found =1;
        return found + count(a,i+1,target);
    }
    public static void main(String[] args) {
        int[] num = { 1,5,42,231,5};
        int output = count(num,0,5);
    System.out.println(output );
    
    }
}
