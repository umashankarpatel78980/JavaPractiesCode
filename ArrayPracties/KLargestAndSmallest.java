public class KLargestAndSmallest {
    public static void KthlarAndSmall(int arr[]) {
        int k = 5;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
            if (i == (k - 1)) {
                System.out.println(arr[i]);
            }
        }
    }

    public static void main(String[] args) {
        int array[] = { 3, 2, 5, 65, 23, 9, 34, 6 };
        KthlarAndSmall(array);

    }
}
