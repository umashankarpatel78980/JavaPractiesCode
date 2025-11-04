public class Unique {
    public static void unique1(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            boolean unique = true;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j] && i != j) {
                    unique = false;
                    break;
                }

            }
            if (unique) {
                System.out.print(arr[i] + " ");
            }
        }

    }

    public static void main(String[] args) {
        int array[] = { 3, 2, 2, 3, 6, 5, 2, 5, 7, 9, 3, 65, 23, 9, 34, 6 };
        unique1(array);

    }
}
