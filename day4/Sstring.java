package day4;
import java.util.*;
public class Sstring {
    public static void main(String[] args) {
        // String s1= new String("Java");
        // StringBuffer s2 = new StringBuffer("Python");
        // StringBuilder s3 = new StringBuilder("SQL");
        // System.out.println("s1: "+s1);
        // System.out.println("s2: "+s2);
        // System.out.println("s3: "+s3);

        // how to change an element in string:
    //     String a = "Java";
    //     String b = a;
    //     System.out.println(a);
    //     a = a.concat(" lab"); // this is the only way to modify data without modifying the location rather it creates a new String
    //    System.out.println(a);
    //     System.out.println(b);

    //     //using delimiter  syntax : String s= Strinig.join("-", " "); the "-" acts as seperator
    //     String s = String.join("#","yoo", "wassup");
    //     System.out.println(s);

    //     //using valueOf -- converts the integer to String, but when printing returns like int
    //     int  n = 777;
    //     String j = String.valueOf(n);
    //     System.out.println(j);

    //     //using repeat 
    //     String i ="HOLY";
    //     System.out.println(i.repeat(3));

    //     //using toCharArray() -- copies String character into a char array:
    //     i.toCharArray();
    //     System.out.println(i);

    //     // using isBlank()--> this checks if the string has any charcters , output is boolean
    //     String k =" ";
    //     System.out.println(k.isBlank()); //there is also isEmpty which checks for lenght of that string,if zero return true 
        
    //     // split()
    //     String l="hello my name is akash singh";
    //     String[] res = l.split(" ");
    //     System.out.println(Arrays.toString(res));
    //     //now charcter by character
    //     char[] ch = l.toCharArray();
    //     System.out.println(Arrays.toString(ch));

    //     //replaceAll
        String y="b12j3o2e";
        System.out.println(y.replaceAll("[0-9]"," "));

        //replace
        String w=" Hello ";
        System.out.println(w.replace("l","p"));
        
        //strip --removes spaces , but not inbetween spaces
        System.out.println(w.strip());

        //trim --legacy removes ascii based spaces
        System.out.println(w.trim());

        //length
        System.out.println(w.length());
        
        //substring
        String sub = w.substring(2); // w.substring(2,4) -> for range
        System.out.println(sub);

        //equals()
        String q=" Hello ";
        System.out.println(w.equals(q));

        // equalsIgnoreCase()
        System.out.println(w.equalsIgnoreCase(q));

        //compareTo()
        System.out.println(w.compareTo(q));
        // contains(), indexOf() , lastIndexOf(), startsWith(), endsWith(),etc





    }


}
