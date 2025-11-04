import java.util.Scanner;

public class FirstWayFORLoop {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter array digits");
        int num = s.nextInt();
        int arr[] =new int[num];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = s.nextInt();
        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
         

    }
}
