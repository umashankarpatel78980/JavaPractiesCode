package homeworkAjaysir;

import java.util.Scanner;

class InvalidQuantityException extends RuntimeException {
    public InvalidQuantityException(String message) {
        super(message);
    }
}

public class BookException {
    private String id;
    private String bookTitle;
    private String authorName;
    private float price;
    private int quantity;
    public BookException(String id, String bookTitle, String authorName, float price, int quantity) {
        this.id = id;
        this.bookTitle = bookTitle;
        this.authorName = authorName;
        this.price = price;
        this.quantity = quantity;
    }
    public void purchase(int quantityP) {
        if (quantityP > this.quantity) {
            throw new InvalidQuantityException("InvalidQuantityException: Quantity not available");
        } else {
            this.quantity -= quantityP;
            System.out.println("Quantity Available : " + this.quantity);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter bookID as a String:");
        String id = sc.nextLine();

        System.out.println("Enter bookTitle as String:");
        String bookTitle = sc.nextLine();

        System.out.println("Enter authorName as String:");
        String authorName = sc.nextLine();

        System.out.println("Enter price as a float:");
        float price = sc.nextFloat();

        System.out.println("Enter quantity available as an integer:");
        int quantity = sc.nextInt();

        System.out.println("Enter quantity purchased as a positive integer:");
        int quantityPurchased = sc.nextInt();

        // Creating a Book object
        BookException b = new BookException(id, bookTitle, authorName, price, quantity);

        // Attempting to purchase
        try {
            b.purchase(quantityPurchased);
        } catch (InvalidQuantityException e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
