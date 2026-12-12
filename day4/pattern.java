package day4;
import java.util.*;
public class pattern {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // int n = input.nextInt();
        // for(int i =0; i<n; i++){
        //     for(int j =0; j<n;j++){
        //         System.out.print((char)(j+97)+" ");
        //     }
        //     System.out.println();
        // }
        // String s = input.next();
        // char[] ch = s.toCharArray();
        // for(int i =0; i <ch.length; i++){
        //     for(int j =0; j<ch.length;j++){
        //         System.out.print(ch[j]+ " ");
        //     }System.out.println();
        // }
        //for reverse
        // for(int i =ch.length-1;i>=0; i--){
        //     for(int j=ch.length-1;j>=0;j--){
        //         System.out.print(ch[j]+" ");
        //     }
        //     System.out.println();
        // }

        //different pattern:

        int n = input.nextInt();
        for(int i =n; i>0; i--){
            for(int j =i; j>0;j--){
                System.out.print(i);
            }
            System.out.println();
        }

    }



}
