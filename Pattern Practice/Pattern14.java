import java.util.Scanner;

public class Pattern14 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter any number");
        int no = s.nextInt();
        for (int i = 1; i <= no; i++) {
            for (int j = 1; j <= no; j++) {
                if (i == 1 || j == 1 || j == no || i == no) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
    }
}
