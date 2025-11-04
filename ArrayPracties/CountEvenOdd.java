import java.util.Scanner;

public class CountEvenOdd {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter array digits");
        int num = s.nextInt();
        int arr[] = new int[num];
        int a=0,b=0;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = s.nextInt();
        }
        for (int j = 0; j < arr.length; j++) {
            if(arr[j]%2==0)
            {
                a++;
            }
            else{
                b++;
            }

        }
        System.out.println("Even digit is "+ a );
        System.out.println("Odd Digit is "+b);

    }
}
