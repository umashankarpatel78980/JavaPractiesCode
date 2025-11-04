public class ReverseElements {
    public static void main(String[] args) {
        int array[] = { 3, 2, 5, 65, 23, 9, 34, 6 };
        
        //Approach 1
        // for (int i = array.length - 1; i >= 0; i--) {
        //     System.out.print(array[i] + " ");
        // }

        //Approch 2
        int start = 0, end = array.length-1;
        while (start <end) {
            int temp = array[start];
            array[start] = array[end];
            array[end] = temp;
            start ++;
            end --;
        }
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }

    }
}
