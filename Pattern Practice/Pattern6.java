import java.util.Scanner;

public class Pattern6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter any number");
        int no = s.nextInt();
        for (int i = 1; i <= no; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = 1; i <= no - 1; i++) {
            for (int j = no - 1; j >= i; j--) {
                System.out.print("*");
            }
            System.out.println();
        }

    }
}
