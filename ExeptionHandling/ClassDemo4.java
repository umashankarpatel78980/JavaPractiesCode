public class ClassDemo4 {
    public static void main(String[] args) {
        int age = 25;// 25;
        if (age < 18) {
            // System.out.println("invalid age");
            // ArithmeticException ae=new ArithmeticException();
            // ArithmeticException ae=new ArithmeticException("invalid age is="+age);
            // throw ae;
            throw new ArithmeticException("invalid age is=" + age);
            /*
             * (1).the throw keyword in java is used to manually throw an exception from a
             * method or any block of code.
             * (2). in java we can create own exception class by using throw keyword.
             * (3).it is also known as user-defined exception or custom exception.
             * (4).we want to generat checked,unchecked,userdefine,predefine exception menually
             * according to our condition so we can use throw keyword.
             */
        } else {
            System.out.println("welcome");
        }
        System.out.println("softw-1");
    }
}
