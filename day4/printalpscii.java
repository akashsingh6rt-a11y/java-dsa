package day4;

public class printalpscii {
    public static void main(String[] args) {
        for(int i =0; i<26;i++){
            System.out.print((char)(i+65)); //65 for cpas, and 97 for small
        }
        for(char ch= 'A'; ch<='Z';ch++){
            System.out.println(ch);
        }
    }
    
}
