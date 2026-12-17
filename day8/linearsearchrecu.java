package day8;

public class linearsearchrecu {
    static int linearSearch(int[] x  , int i  , int target){
        if(i==x.length) return 0;
        if(x[i]==target) return i;
       return  linearSearch(x, i+1, target);
    }
    public static void main(String[] args){
        int[] nums = { 1,2,3,4,23,3232,0};
        System.out.println(linearSearch( nums, 0, 2));
    }
}
