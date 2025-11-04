import java.util.Scanner;

public class Pattern9 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter any number");
        int no = s.nextInt();
        for (int i = no; i >= 1; i--) {
            for (int j = no - 1; j >= i; j--) {
                System.out.print(" ");
            }
            for (int k = 2; k <= i * 2; k++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
