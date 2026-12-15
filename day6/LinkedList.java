package day6;

public class LinkedList {
    static class Node{
        int data;
        Node next;
        Node(int val){
            data=val;
        }   
    }
    int sum=0;
    public static void main(String[] args) {
        // Node n1=new Node(10);
        // Node n2=new Node(20);
        // Node n3=new Node(30);
        // Node n4=new Node(40);
        // Node n5=new Node(50);
        // Node n6=new Node(60);
        // n1.next=n2;
        // n2.next=n3;
        // n3.next=n4;
        // n4.next=n5;
        // n5.next=n6;
        Node head = build(10,20,30,210,99,211);;

        display(head);
         //reverse:
        Node prev =null, curr = head;
        while(curr!=null){
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

        }
                head =prev;

        display(head);
        // int eve=0,odd=0;
        // int sum =0;
        // int max=curr.data;
        // int min=curr.data;
        // while(curr!=null){

        //    if(max<curr.data){//find the max valus;
        //     max=curr.data;
        //    }
        //    if(min>curr.data){
        //     min=curr.data;
        //    }
           curr=curr.next;
        //       if(curr.data%2==0){
        //     eve+=curr.data;
        // }
        // else{
        //     odd+=curr.data;
        // }
        //     sum=sum+curr.data;
        //     curr=curr.next;
         }
        //  System.out.println(max);
        //  System.out.println(min);
        // System.out.println(sum);
        //  System.out.println("even sum:" + eve + " Odd sum:" + odd);
      
        // System.out.println(n1.data+ "--->" +n2.data+"--->"+n3.data+"--->"+n4.data+"--->"+n5.data+"--->"+n6.data+"--->"+n6.next);
    static Node build(int... values){
        Node head = null, tail =null;
        for(int value: values){
                Node node = new Node(value);
                if(head==null) head =node;
                else{
                    tail.next=node;
                }
                tail = node;
            }
            return head;


}
static void display(Node head){
    if(head ==null){
      System.out.print("empty"); return;
    }
    Node cur=head;
    int sum=0;
    do{
        System.out.println(cur.data);
        cur=cur.next;
    }while(cur!=null);
    System.out.println(" ");
}
}
