package homeworkAjaysir;

import java.util.Scanner;

public class PizzaOrderSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enetr pizza Details:");
        System.out.println("enter baseprice:");
        double baseprice = sc.nextDouble();
        System.out.println("enter toppingPrice:");
        double toppingPrice = sc.nextDouble();
        System.out.println("enter selecttopping:");
        int selecttopping = sc.nextInt();
        Pizza p = new Pizza(baseprice, toppingPrice, selecttopping);
        DiscountedPizza dp = new DiscountedPizza(baseprice, toppingPrice, selecttopping);
        System.out.printf("Price without discount: %.2f%n", p.calculatePrice());
        System.out.printf("Price with discount: %.2f%n", dp.calculatePrice());
    }
}

class Pizza {
    private double basePrice;
    private double toppingCost;
    private int selecttopping;

    public Pizza(double basePrice, double toppingCost, int selecttopping) {
        this.toppingCost = toppingCost;
        this.basePrice = basePrice;
        this.selecttopping = selecttopping;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public void setToppingCost(double toppingCost) {
        this.toppingCost = toppingCost;
    }

    public void setSelecttopping(int selecttopping) {
        this.selecttopping = selecttopping;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public double getToppingCost() {
        return toppingCost;
    }

    public int getSelecttopping() {
        return selecttopping;
    }

    public double calculatePrice() {
        return (getBasePrice() + (getToppingCost() * getSelecttopping()));

    }

    public String toString() {
        return getBasePrice() + "\n" + getToppingCost() + "\n" + getSelecttopping();
    }
}

class DiscountedPizza extends Pizza {
    public DiscountedPizza(double basePrice, double toppingCost, int selecttopping) {
        super(basePrice, toppingCost, selecttopping);
    }

    public double calculatePrice() {
        if (getSelecttopping() > 3) {
            return (getBasePrice() + (getToppingCost() * getSelecttopping() * 0.9));
        } else {
            return (getBasePrice() + (getToppingCost() * getSelecttopping()));
        }
    }

    public String toString() {
        return getBasePrice() + "\n" + getToppingCost() + "\n" + getSelecttopping();
    }

}
