package day8;
import java.util.*;
public class recur1p {
//    static  int count =0;
//    static void printeven(int x){
//     count+=2;
//     if(count<=x){
//           System.out.println(count);
//              printeven(x);

//     }
//    }
//    static int count1 =0;
//    static void printodd(int x){
//     count1+=1;
//     if(count1<=x){
//         if(count1%2!=0){
//         System.out.println(count1);
//     }
//     printodd(x);
//    }
//    }
//    static int num=1;
//    static void revprinteven(int x){
    
//     if(x>num){
//         if(x%2==0){
//             System.out.println(x);
            
//         }
//         revprinteven(x-1);
//     }
//    }
//    static void revprintodd(int x){
//     if(x>=1){
//         if(x%2!=0){
//             System.out.println(x);
//         }
//         revprintodd(x-1);
//     }
//    }
static int counts=0;
    static void multitable(int x,int count){
        counts++;
        if(counts<=count){
            System.out.println(x+ " * " + counts + " = " + x*counts);
            multitable(x,count);
           
        }
    }
    static int k=1;
    static void revmultitable(int x, int count){
        if(count>k){
           System.out.println(x+ " * " + count + " = " + x*count );
           revmultitable(x, --count);
        }
        
    }
    // static void primepalindrome(int prime){
    //     int p = prime;
    //     if(prime>0){
    //         if(prime%)
    //     }
    // }

    public static void main(String[] args) {
        // printeven(10);
        // printodd(10);
        // revprinteven(10);
        // revprintodd(12);
        // multitable(8, 10);
        revmultitable(8, 10);

    }

}
