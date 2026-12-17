package day8;

public class recurfibonnaci {
     static  int  start =0;
     static   int second =1;
     static void fibo(int n){
        int temp;
        temp=start+second;
         if(n>=1){
         System.out.print(temp+ " ");
         start=second;
         second=temp;
         fibo(--n);
         
      }
    }
    public static void main(String[] args) {
            
        System.out.print(start+ " ");
        System.out.print(second+ " ");
        fibo(5);
    }
}
