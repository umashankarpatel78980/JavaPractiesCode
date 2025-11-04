import java.util.Scanner;

public class AddElements {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter array digits");
        int num = s.nextInt();
        int arr[] = new int[num];
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = s.nextInt();
        }
        for (int j = 0; j < arr.length; j++) {
            sum = sum + arr[j];

        }
        System.out.print(sum);

    }
}
