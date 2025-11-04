package homeworkAjaysir;

abstract public class Payment {
     double amount;
     String transactionID;
    public Payment(double amount, String transactionID){
        this.amount=amount;
        this.transactionID=transactionID;
    }
    abstract public void processPayment();
    public void displayDetails(){
        System.out.println("Transaction ID :"+transactionID);
        System.out.println("Amount :"+amount);
    }
    public static void main(String[] args) {
        CreditCardPayment c=new CreditCardPayment(0, null, null);
        c.processPayment();
        c.displayDetails();
        PaypalPayment p=new PaypalPayment(0, null, null);
        p.processPayment();
        p.displayDetails();
    }
}
class CreditCardPayment extends Payment{
    private String cardNumber;
    public CreditCardPayment(double amount,String transactionID,String cardNumber){
        super(amount, transactionID);
        this.cardNumber=cardNumber;
    }
    public void processPayment(){
        System.out.println("Processing credit card payment for amount: "+amount+".");
    };
}
class PaypalPayment extends Payment{
    private String paypalID;
    public PaypalPayment(double amount,String transactionID,String paypalID){
        super(amount, transactionID);
        this.paypalID=paypalID;
    }
    public void processPayment(){
        System.out.println("Processing PayPal payment for amount:"+amount+".");
    };
}
