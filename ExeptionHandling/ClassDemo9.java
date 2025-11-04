import java.io.*;

public class ClassDemo9 {
    // static void show(){
    // PrintWriter pw= new PrintWriter("xyz.txt");//exeption display
    // pw.println("softweres");
    // pw.close();
    // }
    // public static void main(String[] args) {
    // System.out.println("softw-1");
    // show();//exeption display
    // System.out.println("softw-2");
    // }

    /*
     * try and catch keyword handle the exception but throws keyword only throw the
     * exception of calling mathod so we have to use "throwsANDfileexceptionname"
     * all the places where method call.
     */

    // static void show() throws FileNotFoundException {
    // PrintWriter pw = new PrintWriter("xyz.txt");
    // pw.println("softweres");
    // pw.close();
    // }
    // public static void main(String[] args) throws FileNotFoundException {
    // System.out.println("softw-1");
    // show();
    // System.out.println("softw-2");
    // }
          
    /*================================================== */
    
    // static void show2(){
    // PrintWriter pw = new PrintWriter("xyz.txt");
    // }
    // static void show1(){
    // show2();
    // }
    // public static void main(String[] args) {
    // System.out.println("softw-1");
    // show1();
    // System.out.println("softw-2");
    // }

    /* throw keyword is dropdown to the calling method/privious method. it is not
     * hendel exception but it is again dropdown to the privious method and the
     * process is continue untill it reach upto the main method.this process is
     * called as "exception propagation".
     * (but we can also used to try and catch keyword for unchecked exception) */

    // static void show2() throws FileNotFoundException {
    //     PrintWriter pw = new PrintWriter("xyz.txt");
    //    }

    // static void show1() throws FileNotFoundException {
    //     show2();
    // }

    // public static void main(String[] args) throws FileNotFoundException {
    //     System.out.println("softw-1");
    //     show1();
    //     System.out.println("softw-2");
    //}


    /* (but we can also used to try and catch keyword for unchecked exception) */

    static void show2() throws FileNotFoundException {
        try{
         PrintWriter pw = new PrintWriter("xyz.txt");
        }
        catch(FileNotFoundException a){
         System.out.println("softweres");
        }
     }
 
     static void show1() throws FileNotFoundException {
         show2();
     }
 
     public static void main(String[] args) throws FileNotFoundException {
         System.out.println("softw-1");
         show1();
         System.out.println("softw-2");
     }
}
