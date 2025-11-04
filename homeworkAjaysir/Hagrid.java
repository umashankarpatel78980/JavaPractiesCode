package homeworkAjaysir;

import java.util.*;

public class Hagrid {
    int intValue;
    double doubleValue;

    public int sqrt(int intValue) {
        return intValue * intValue;
    }

    public double sqrt(double doubleValue) {
        return doubleValue * doubleValue * doubleValue;
    }

    public String toString() {
        return intValue + "\n" + doubleValue;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (sc.hasNextInt()) {

        } else if (sc.hasNextDouble()) {

        }
        System.out.println("Enter the digit:");

        Hagrid h = new Hagrid();
    }
}
