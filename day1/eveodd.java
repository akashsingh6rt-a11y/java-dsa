package day1;

public class eveodd {
    public static void main(String[] args) {
        int  eve=0, odd=0;
        int[] num = {-1,-9,0,-5,2};
        for(int i=0; i<num.length;i++){
            if(num[i]%2==0){
                     eve++;
            }
            else{
                odd++;
            }
        }
        System.out.println("Number of even elements is " + eve);
        System.out.println("Number of odd elements is "+odd);
    }
}
