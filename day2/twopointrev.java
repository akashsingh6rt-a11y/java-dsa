package day2;
import java.util.*;
public class twopointrev {
    public static void main(String[] args) {
        // int[] arr ={10,20,30,40,50};
        // int left = 0, right = arr.length-1;
        // while(left<right){ 
        //     int temp = arr[left];
        //     arr[left] =arr[right];
        //     arr[right] = temp;
        //     left++;
        //     right--;
        // }
        // System.out.print(Arrays.toString(arr));
        //for charcter:
        char[] s = "akash".toCharArray();
        String original = new String(s); //convert the array to string
        int left =0, right=s.length-1;
        while(left < right){
            char temp = s[left];
            s[left++]=s[right];
            s[right--] = temp;
        }
            // to check if palindrome or not :
        String rev = new String(s);
        if(original.equals(rev)){
            System.out.println("It ios a palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }
    }
}
