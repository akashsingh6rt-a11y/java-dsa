package day4;
import java.util.*;
public class currency {
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
//    int n = input.nextInt();
//    System.out.println("500 Note -------> " + n/500); n%=500;
//    System.out.println("200 Note -------> " + n/200); n%=200;
//    System.out.println("100 Note -------> " + n/100); n%=100;
//    System.out.println("50 Note  -------> " + n/50); n%=50;
//    System.out.println("20 Note  -------> " + n/20); n%=20;
//    System.out.println("10 Note  -------> " + n/10); n%=10;
//    System.out.println("5 coin   -------> " + n/5); n%=5;
//    System.out.println("2 coin   -------> " + n/2); n%=2;
//    System.out.println("1 coin   -------> " + n/1); n%=1;
 int n =9;
 int total =0;
   while(n>0){
    int notes=input.nextInt();
    int nos=input.nextInt();
    System.out.print("number of notes : " +notes + "-----> " +nos);

    total=total+(notes*nos);
    n--;
    
      
   }
   System.out.println(total);


}
}
