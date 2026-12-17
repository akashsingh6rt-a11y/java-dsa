package day8;

public class fibonacci {
    public static void main(String[] args) {
        int start = 0;
        int second = 1;
        int n = 5;
        System.out.print(start+ " ");
        System.out.print(second + " ");
        for( int i =0; i<n;i++){
            int temp = start+second;
            System.out.print(temp + " ");
            start = second;
            second =temp;

        }
    }
}
