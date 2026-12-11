package day2;
import java.util.*;
public class exacode {
    public static void main(String[] args) {
        int  target = 8;
       int[] arr = {8,3,5,3,9,3}; /* 
        for(int i = 0 ; i<arr.length; i++){
            if(arr[i]==target){
                count ++;
            }
        }*/
        long count = Arrays.stream(arr).filter(x-> x==target).count();
        System.out.println(count);
    }
}
