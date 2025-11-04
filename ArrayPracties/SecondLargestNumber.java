import java.util.*;
public class SecondLargestNumber {
    public static void main(String[] args) {
        int array[] = { 3, 2, 5, 65, 23, 9, 34, 6 };
    //     int largest = Integer.MIN_VALUE;
    //     int second_largest = Integer.MIN_VALUE;

    //     for (int i = 0; i < array.length; i++) {
    //         if (largest < array[i]) {
    //             second_largest = largest;
    //             largest = array[i];
    //         } else if (array[i] > second_largest && array[i] != largest) {
    //             second_largest = array[i];
    //         }
            
    //     }
    //     if (second_largest == Integer.MIN_VALUE) {
    //         System.out.println("there is no second largest element in list");
    //    } else {
    //        System.out.println("second largest value is : " + second_largest);
    //    }
     Arrays.sort(array);
      
        System.out.println(array[array.length-3]);
      
    }
}
