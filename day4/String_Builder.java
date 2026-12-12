package day4;
import java.util.*;
public class String_Builder {
    public static void main(String[] args) {

    
    StringBuilder S = new StringBuilder ("Docter voom");
    S.append(" GOAAAAAAAAST");
    System.out.println(S);
    S.insert(1,"GOD");
    System.out.println(S);
    System.out.println(S.delete(0, 3));
    System.out.println(S.deleteCharAt(3));
    System.out.println(S.replace(0, 4, "go"));
    System.out.println(S.capacity());
  //  System.out.println(S.toString());
    System.out.println(S.length());
}
}