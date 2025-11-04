import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter any number");
        int number = s.nextInt();
        int temp = 0, rem = 0, rev = 0;
        temp = number;
        while (temp > 0) {
            rem = temp % 10;
            rev = rev * 10 + rem;
            temp = temp / 10;
        }
        if (number == rev) {
            System.out.println(number + "is palindrom number");
        } else {
            System.out.println(number + "is nonpalindrom number");
        }
    }
}
