import java.io.*;
/*this program error display without import java.io pacages */
public class ClassDemo5 {
    public static void main(String[] args) throws FileNotFoundException
    /* throw keyword always used with resourse diclarationand also with checked exceptionfile name*/
    {
         

        // ========("FileNotFoundExcep error display")==========
         
        System.out.println("softw-1");
        PrintWriter pw=new PrintWriter("xyz.txt");
        pw.print("softwaves");
        pw.close();
        System.out.println("softw-2");

        /*==========("First way for handling")==================*/
          
          // System.out.println("softw-1");
          // try{
          // PrintWriter pw=new PrintWriter("xyz.txt");
          // pw.print("softwaves");
          // pw.close();
          // }
          // catch(FileNotFoundException e){
          // System.out.println("softwaves");
          // }
          // System.out.println("softw-2");

        /*=====("second way for throw exception to calling methode")=====*/

        // System.out.println("softw-1");
        // PrintWriter pw=new PrintWriter("xyz.txt");
        // pw.print("softweves");//it is print within the file.
        // System.out.println("softw-2");
        // pw.close();
        
        // /*we can not write any statement after {"pw.close();"} closing the file */
        // //System.out.println("softw-3");

    }
    
}
