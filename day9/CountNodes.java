package day9;

public class CountNodes {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
        }
    }

//     // 1. Inorder Traversal (Left -> Root -> Right)
    static void inorder(Node head) {
        if (head == null) return;
        inorder(head.left);
        System.out.print(head.data + " ");
        inorder(head.right);
    }

//     // 2. Calculate Tree Height (number of nodes along longest path)
//     static int getHeight(Node head) {
//         if (head == null) return 0;
//         int leftHeight = getHeight(head.left);
//         int rightHeight = getHeight(head.right);
//         return Math.max(leftHeight, rightHeight) + 1;
//     }
//    static int findMax(Node head) {
//     if (head == null) return 0;
//     if(head.data > temp){
//         temp=head.data;
//     }
//     if(findMax(head.left) > temp){
//         temp=findMax(head.left);

//     }
//     if(findMax(head.right)>temp){
//         temp=findMax(head.right);
//     }
//     return temp;

// }

//     static int count=1;
//     // 3. Count Total Nodes
//     static int countNodes(Node head) {
//         if(head==null) return 0;
//         return count + countNodes(head.left) + (countNodes(head.right));
//     }
//     static int temp=0;
//     static int countleaf(Node head){
//             if(head ==null) return 0;
//             if(head.left == null && head.right==null){
//                 return 1;
//         }
//         return countleaf(head.left )+countleaf(head.right);
//     }
//     static int sum =0;
//     static int sumofNode(Node head){
//         if(head==null){
//             return sum;
//         }
//         return head.data + sumofNode(head.left)+sumofNode(head.right);
//     }
    // static void add(Node root, int val){
    //     if(root!=null){
    //         if(root.left==null){
    //            root.left= new Node(val);
    //         }
    //         else if(root.right==null)
    //            root.right = new Node(val);
    //         }

    //     }
    static void add(Node root, int val){//bst add
        if(root!=null){
            if(root.left==null){
                if(val<root.data)
                root.left =new Node(val);
            }
            if(root.right==null){
                if(val>root.data){
                    root.right = new Node(val);
                }
            }
            
        }
    }
   static  boolean search (Node root,int target){
        if(root!=null){
            if(target==root.data) return true;
            if(target <root.data) return search(root.left,target);
            if(target>root.data) return search(root.right,target);
            else return false;
        }
        return false;
    }


    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(6);
        root.left.right = new Node(5);

        System.out.println("Root: " + root.data);
        add(root, 8);

        System.out.print("Inorder: ");
        inorder(root);
        System.out.println();
        boolean result = search(root,3);
        System.out.println(result);
        // System.out.println("Height: " + getHeight(root));
        // System.out.println("Total Nodes: " + countNodes(root));
        // System.out.println();
        // System.out.println(countleaf(root));
        // System.out.println(sumofNode(root));
        // System.out.println(findMax(root));
    }
}
