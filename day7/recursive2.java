package day7;

public class recursive2 {
    static int count =1;
    static int method(int n ){
        System.out.println(count);
        count++;
        if(count>n){
          return 0;
        }
        return method(n);
    }
    public static void main(String[] args) {
        method(10);
    }
}
