package day8;

public class Node {
    int data;
    Node left , right;
    static int height;
    Node(int data){
        this.data=data;

    }
   static  void inorder(Node head){
        if(head==null) return;
        inorder(head.left);
        System.out.print(head.data + " ");
        inorder(head.right);
    }
    static void levelorder(Node head){
        if(head!=null){
            head.height++;
        if(head.left!=null || head.right!=null){
            head.height++;
            levelorder(head.left);
            levelorder(head.right);
            System.out.println("height"+ height);
        }
        }
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left= new Node(4);
     root.left.right = new Node(5);
       System.out.println("Root: " + root.data);
       inorder(root);

    }

}
