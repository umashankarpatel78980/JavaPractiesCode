import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter any one oa more digit number");
        int no = s.nextInt();
        int leng = 0, temp1 = no;
        while (temp1 != 0) {
            leng = leng + 1;
            temp1 = temp1 / 10;
        }
        int temp2 = no;
        int arm = 0, rem = 0;
        while (temp2 != 0) {
            int mul = 1;
            rem = temp2 % 10;
            for (int i = 1; i <= leng; i++) {
                mul = mul * rem;
            }
            arm = arm + mul;
            temp2 = temp2 / 10;

        }
        if (arm == no) {
            System.out.println(no + "is armstrong");
        } else {
            System.out.println(no + "is not armstrong");
        }
    }
}
