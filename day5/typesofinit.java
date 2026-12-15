package day5;

public class typesofinit {
    String name;
    int age;
    String branch;
    //using constructor:
    typesofinit(String Name, int Age, String Branch){
        this.name=Name;
        this.age=Age;
        this.branch=Branch;
        System.out.print(name+ "\n" +age+ "\n" + branch);
    }
    public static void main(String[] args) {
        typesofinit s1= new typesofinit("Akash",20,"cs");


        // typesofinit s1 = new typesofinit();
        // s1.name="Akash";
        // s1.age=12;
        // s1.branch="cyber security";
        // System.out.println("Name: "+s1.name);
        // System.out.println("Name: "+s1.age);
        // System.out.println("Name: "+s1.branch);
        
        // typesofinit s2 = new typesofinit();                                       
        // System.out.println("Name: "+s2.name);



    }






}
