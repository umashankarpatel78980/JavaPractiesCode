package homeworkAjaysir;

import java.util.Scanner;

interface principle {
    double retrival();
}

interface interestRate {
    double retrival();
}

public class Loan implements principle, interestRate {
    double P;
    double R;
    int N;

    public Loan(double P, double R, int N) {
        this.P = P;
        this.R = R;
        this.N = N;
    }

    public double retrival() {
        double TotalInterest = P * R * N;
        return TotalInterest;
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the principle: ");
        double P = sc.nextDouble();
        System.out.println("Enter the annual intrest rate: ");
        double R = sc.nextDouble();
        System.out.println("Enter the year: ");
        int N = sc.nextInt();
        principle p = new Loan(P, R, N);
        if (P <= 0 || R <= 0 || N <= 0) {
            System.out.println("Invalid input values!");
        } else {
            System.out.printf("Total interest paid: Rs.%.2f%n", p.retrival());

        }
    }
}
