package day7;

import day4.printalpscii;

public class recursive{
    static int count=1;
    static void printnum(int num){
         System.out.println(count);
         count++;
           
        if(count<=num){
           
            printnum(num);
        }
    }
    public static void main(String[] args) {
        printnum(10);
    }
}