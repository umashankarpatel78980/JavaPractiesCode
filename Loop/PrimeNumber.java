import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter any number");
        int no = s.nextInt();
        int temp = 0;
        for (int i = 2; i < no-1; i++) {
            if (no % i == 0) {
                temp++;
            }
        }
        if (temp == 0) {
            System.out.println(no + " is a prime number");
        } else {
            System.out.println(no + " is a nonprime number");
        }
    }
}
