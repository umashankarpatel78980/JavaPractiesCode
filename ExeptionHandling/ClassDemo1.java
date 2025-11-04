public class ClassDemo1 {
    public static void main(String[] args) {
        System.out.println("connection open");
        System.out.println("100 line code");
        /*
         * (1). when come chances exception statement then we can write riscy code or
         * exception line/statement within try block.
         * (2).anyone statement,we can not write between try and catch block.
         * 
         */
        try {
            int x = 100;
            int y = 0;// 2;//abhi;
            System.out.println(x / y);
        }
        /*
         * (1).we can use multiple catch block with single try block.
         * (2).catch block is a exception handling block.
         * (3).we can not use catch block without using try block.
         * (4).when exception is not occure in try block then catch block will not execute.
         */
        catch (ArithmeticException e) {
            System.out.println(e);
        }
        System.out.println("7000 line code");
        System.out.println("connection close");
    }
}
