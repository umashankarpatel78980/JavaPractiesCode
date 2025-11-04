package homeworkAjaysir;

import java.util.Scanner;

public class PaymentProccesing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the amount to be paid: ");
        double amount = sc.nextDouble();
        PaymentGateway p=new CreditCardPayment();
        p.processPayment(amount);
        PaymentGateway p1=new UPIPayment();
        p1.processPayment(amount);

    }
}
 interface PaymentGateway {
    void processPayment(double amount);
}
class CreditCardPayment implements PaymentGateway{
     public void processPayment(double amount){
        System.out.println("Credit Card Payment: rs" + amount);
     }
}
class UPIPayment implements PaymentGateway{
    public void processPayment(double amount){
        System.out.println("UPI Payment: rs" + amount);
    }
}
