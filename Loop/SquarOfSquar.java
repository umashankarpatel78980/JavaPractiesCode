import java.util.Scanner;

public class SquarOfSquar {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter any number");
        int number = s.nextInt();
        System.out.println("pawar of the number");
        int repeat=s.nextInt();
        int result,temp=1;
        for (int i = 1; i <=repeat ; i++) {
            result = number * temp ;
            System.out.println("squer of "+i+" is :"+result);
            temp =result;
        }
    }
}
