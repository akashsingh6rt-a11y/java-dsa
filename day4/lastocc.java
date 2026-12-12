
package day4;
import java.util.*;
public class lastocc {
    public static void main(String[] args) {
        int target = 2;
        Integer[] arr = {1,2,2,3,3,2,5};
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(arr));
        System.out.println(list.lastIndexOf(target));

    }
    
}

// public class lastocc {
//     public static void main(String[] args) {
//         int target = 2;
//         Integer[] arr = {1, 2, 2, 3, 3, 2, 5};
//         ArrayList<Integer> list = new ArrayList<>(Arrays.asList(arr));
//         System.out.println(list.lastIndexOf(target)); // Outputs: 5
//     }
// }

