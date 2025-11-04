public class ClassDemo3 {
    public static void main(String[] args) {
        System.out.println("connection open");
        System.out.println("100 line code");
        
        try {
            System.out.println("softw-1");
            int x = 100;
            System.out.println("softw-2");
            int y = 2;//0;//abhi;
            System.out.println(x / y);
            System.out.println("softw-3");
        }
        catch (ArithmeticException e) {
            System.out.println(e);
        }
        finally{
        System.out.println("connection close");
        }
        System.out.println("softw-4");
    }
}
/*==========("3 case")=========
 * case-1. when anyone exception is not generate in our program.("2")
 *         then,( connection open , 100 line code,  softw-1,  softw-2, 50, softw-3, connection close, softw-4)
 *     
 * case-2. when anyone exception is generate in our program but we handeld this exception.("0")
 *         then,( connection open , 100 line code,  softw-1,  softw-2, Arithmatic exception, connection close, softw-4)
 *               
 * case-3. when anyone exception is generate in our program but we didn't handeld this exception.("abhi")
 *         then,( connection open , 100 line code,  softw-1,  softw-2,  connection close,NumberFormateExeption:for input string "abhi")
 *               
 */