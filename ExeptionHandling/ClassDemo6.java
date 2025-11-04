 public class ClassDemo6 {
    public static void main(String[] args) // throws ArithmeticException
    {
        /*
         * (1).throws keyword do not apply on unchecked exception.
         * (2).throws keyword throw only warnning not a error.
         * (3).it is apply only checked/compiletime exception.
         * (but we can also used to try and catch keyword for checked and unchecked exception handling)
         */

        /* =======("ArithmeticException")========= */

        
        // System.out.println("softw-1");
        // System.out.println(10/0);
        // System.out.println("softw-2");
        

        System.out.println("softw-1");
        try {
            System.out.println(10 / 0);
        } catch (ArithmeticException a) {
            System.out.println("softweres");
        }
        System.out.println("softw-2");

    }
}
