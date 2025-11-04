import java.util.Scanner;

public class ScannerDemo {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter age");
        int age = s.nextInt();
        System.out.println("Enter any phone number");
        long phone = s.nextLong();
        System.out.println("Enter  name");
        String name = s.next();
        System.out.println("Enter gender");
        char gender = s.next().charAt(0);

        System.out.println("age=" + age);
        System.out.println("phone=" + phone);
        System.out.println("name=" + name);
        System.out.println("gender=" + gender);
    }
}