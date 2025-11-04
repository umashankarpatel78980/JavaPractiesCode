import java.util.Scanner;

public class CalculatorSwitchCase {
    public static void main(String args[])
    {
      Scanner s=new Scanner(System.in);
      System.out.println("Enter first no1");
      int no1=s.nextInt();
      System.out.println("Enter second no2");
      int no2=s.nextInt();
      System.out.println("Enter symbol(+,-,%,*,/)");
      String sym=s.next();
      switch (sym) {
        case "+": System.out.println("result"+ (no1+no2));
            break;
        case "-": System.out.println("result"+(no1-no2));
            break;
        case "/": System.out.println("result"+(no1/no2));
            break;
        case "%": System.out.println("result"+(no1%no2));
            break;
        case "*": System.out.println("result"+(no1*no2));
            break;
        default: System.out.println("symbol is invalid");
            break;
      }


    }
}
