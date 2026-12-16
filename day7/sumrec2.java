package day7;

public class sumrec2 {
    static int count = 1;
    static int sum =0;
    static int sum(int n){
        sum+=count;
        count++;
        if(count>n){
            return sum;
        }
        return sum(n);
    }
    public static void main(String[] args) {
        int result = sum(10);
        System.out.println(result);
         System.out.println(sum(11021));
    }
}
