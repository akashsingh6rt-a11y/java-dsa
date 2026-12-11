package day1;

public class largest {
    public static void main(String[] args) {
        int[] arr={10,20,90,89};
        int smallest=arr[0];
        for(int i =0 ; i<arr.length; i++){
            if(smallest > arr[i]){
                smallest = arr[i];
            }
        }
        System.out.println(smallest);
    }
}
