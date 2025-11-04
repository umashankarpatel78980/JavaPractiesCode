import java.util.Scanner;;

public class FactorialUsingRecurtion {
    static int fact = 1;

    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);
        System.out.println("enter any number");
        int no = s.nextInt();
        // FactorialUsingRecurtion f = new FactorialUsingRecurtion();
        calcufact(no);
        System.out.println("factorial of " +no  + " is= " + fact);
    }

    static void calcufact(int no) {
        if (no >= 1) {
            fact = fact * no;
            calcufact(no - 1);
        }
    }

}
