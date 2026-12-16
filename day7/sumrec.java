package day7;

public class sumrec {
    static int count =0;
    static int sum=0;
    static int sum(int n){
        count++;
        if(count<=n){
            sum+=count;
            sum(n);
        }
        return sum ;
    }

   public static void main(String[] args) {
    System.out.println(sum(10));
   }


}
