package day1;

public class sqaoffarr {
    public static void main(String[] args) {
        int[] arr = {2,3,4,5,6};
        
        int[] num=arr;
        for(int i =0; i<arr.length ; i++){
            arr[i]*=arr[i];
        }
        for(int i =0 ; i<arr.length; i++){
        System.out.println(num[i]);}
    }
}
