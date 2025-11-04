import java.util.Scanner;

public class Pattern20 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter any number");
        int no = s.nextInt();
        for (int i = 1; i <= no; i++) {
            int k = i;
            for (int j = 1; j <= i; j++) {
                System.out.print(k+" ");
                k = k + no - j;
            }
            System.out.println();
        }

    }
}
