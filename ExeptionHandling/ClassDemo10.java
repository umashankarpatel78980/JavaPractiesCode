import java.io.*;

public class ClassDemo10 {
    public static void main(String[] args) {
        /* we can use multiple catch block with one try block */
         
        //System.out.println("softw-1111");
        // try {
        // int x = 10;
        // int y = "abhi";//2;//0;
        // System.out.println(x / y);
        // } catch (ArithmeticException a) {
        // System.out.println(a);
        // } catch (NumberFormatException e) {
        // System.out.println(e);
        // }
        // System.out.println("softw......2222");

        /*
         * (1).we can handle multiple exception with one catch block using OR
         * oprator/pipe (|)
         * (2).when we give single digit like 10 so, we get
         * ArrayIndexOutOfBoundsException.
         * (3).when we give (Exception e) within catch block argument so that will
         * cover all type of exceptions.
         */
        System.out.println("softw-1111");
        try {
            int x = 10;
            int y = 0;// "abhi";//2;//
            System.out.println(x / y);
         }
         catch (ArithmeticException | NumberFormatException | ArrayIndexOutOfBoundsException e) {
            System.out.println(e);
        } catch (Exception e) {
            System.out.println(e);
        }
        /*
         * we can use super class after cild class but if we do not use child class
         * after super class so compiler error occure becouse super class handel all the exception.
         * like= after try block----
         */
        //  catch (Exception e) {
        // System.out.println(e);
        // System.out.println(e.toString());//(Exceptionname:discription msg)
        // System.out.println(e.getMessage());//(only discription msg)
        // e.printStackTrace();//(Exceptionname:discription msg at(classDemoname.java:30))
        //  }catch ( ArithmeticException | NumberFormatException|ArrayIndexOutOfBoundsException e) {
        //  System.out.println(e);
        //  }

        /*
         * when we handel multiple exception with one catch block using a pipe(|) then
         * it should not contain any parent-child relationship between the exception.
         */
        // catch(ArithmeticException|Exception e){
        //     System.out.println(e);
        // }
        System.out.println("softw......2222");

    }
}
