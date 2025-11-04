public class ClassDemo2 {
    public static void main(String[] args) {
        System.out.println("connection open");
        System.out.println("100 line code");
        /*
         * (1). when come chances exception statement then we can write riscy code or
         * exception line/statement withing try block.
         * (2).anyone statement,we can not write between try and catch block.
         */
        try {
            int x = 100;
            int y = 0;// 2; //abhi;
            System.out.println(x / y);
        }
        /*
         * (1).it is always executable block. catch block is executed when exception is
         * generated in try block but the finally block is always executed irrespective
         * of whether the exeption is generated or not.
         * (2).we can use only one finaly block with one try block.
         * (3).finally block is a cleanup block// close database//close file //memory
         * reliese.
         * (4).if exception has in our program and if we do not handle exception using
         * catch block so frist finally block execute after that  error is display.
         * 
         *  Finally block not do work =
         * 1) if whithin the try block wrriten system.exit();
         * 2) any error whithin try block.
         * 3) without catch block only execute unchecked exeption we can't execute checked exeption.
         */
        finally {
            System.out.println("connection close fo try block");
        }
        System.out.println("7000 line code");

        System.out.println("connection close");
    }
}
