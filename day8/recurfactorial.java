package day8;
import java.util.*;
public class recurfactorial {
    static int product =1;
    static int factorial ( int n ){
        if(n>=1){
            product=product*n;
            factorial(n-1);
        }
        return product;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int n = input.nextInt();
        System.out.println(factorial(n));
    }




}
