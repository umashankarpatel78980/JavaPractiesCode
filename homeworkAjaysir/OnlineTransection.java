package homeworkAjaysir;

import java.util.Scanner;

public class OnlineTransection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter detail:");
        System.out.println("Enter transection id:");
        int transectionId = sc.nextInt();
        System.out.println("Enter amount:");
        double amount = sc.nextDouble();
        sc.nextLine();
        System.out.println("Enter recipient:");
        String recipient = sc.nextLine();
        System.out.println("Enter merchant:");
        String merchant = sc.nextLine();
        System.out.println("Enter billType:");
        String billType = sc.nextLine();
        PeerToPeerTransaction ptp = new PeerToPeerTransaction(transectionId, amount, recipient);
        System.out.println("peer-To-Peer Transaction:");
        System.out.println("Transaction ID: " + ptp.getTransactionId());
        System.out.println("Amount: $" + ptp.getAmount());
        System.out.println("Recipient: " + ptp.getRecipient());
        System.out.println();
        OnlinePurchaseTransaction op = new OnlinePurchaseTransaction(transectionId, amount, merchant);
        System.out.println("Online purchase Transaction:");
        System.out.println("Transaction ID: " + op.getTransactionId());
        System.out.println("Amount: $" + op.getAmount());
        System.out.println("Merchant: " + op.getMerchant());
        System.out.println();
        BillPaymentTransaction bp = new BillPaymentTransaction(transectionId, amount, billType);
        System.out.println("Bill Payment Transaction:");
        System.out.println("Transaction ID: " + bp.getTransactionId());
        System.out.println("Amount: $" + bp.getAmount());
        System.out.println("Bill Type: " + bp.getBillType());

    }
}

class Transaction {
    private int transactionId;
    private double amount;

    public Transaction(int transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public double getAmount() {
        return amount;
    }

    public String toString() {
        return "Transaction ID: " + transactionId + "\nAmount: $" + amount;
    }
}

class PeerToPeerTransaction extends Transaction {
    private String recipient;

    public PeerToPeerTransaction(int transactionId, double amount, String recipient) {
        super(transactionId, amount);
        this.recipient = recipient;
    }

    public String getRecipient() {
        return recipient;
    }

    public String toString() {
        return "Peer-to-Peer Transaction:\n" + super.toString() + "\nRecipient: " + recipient;
    }
}

class OnlinePurchaseTransaction extends Transaction {
    private String merchant;

    public OnlinePurchaseTransaction(int transactionId, double amount, String merchant) {
        super(transactionId, amount);
        this.merchant = merchant;
    }

    public String getMerchant() {
        return merchant;
    }

    public String toString() {
        return "Online Purchase Transaction:\n" + super.toString() + "\nMerchant: " + merchant;
    }
}

class BillPaymentTransaction extends Transaction {
    private String billType;

    public BillPaymentTransaction(int transactionId, double amount, String billType) {
        super(transactionId, amount);
        this.billType = billType;
    }

    public String getBillType() {
        return billType;
    }

    public String toString() {
        return "Bill Payment Transaction:\n" + super.toString() + "\nBill Type: " + billType;
    }
}
