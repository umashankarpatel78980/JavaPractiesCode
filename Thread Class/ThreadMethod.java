 import java.lang.*;

// public class ThreadMethod {
// public static void main(String[] args) {
// System.out.println("Hello");
// System.out.println(Thread.currentThread().getName());// main
// /* where "Thread" is class and "CurrentThread()" is a Static method so that we
// * can call directly by using Thread class which we can take refrence value of
// * the class and "getName()" retun the name of theThread after refrence providing of
// *  current class.so it will give Thread name "main".and "main" Thread created by the jvm. */
// // System.out.println(10 / 0);
// /* if we give ArithmeticException so it will desplay "Exception in thread
// "main"
// * java.lang.ArithmeticException:".*/

// =====================================================//

// /* we can also change the name of the Thread by using setName(). like= */
// Thread.currentThread().setName("Umashankar");// changed Thread name "main" to
// "Umashankar"
// System.out.println(10 / 0);
// /* but if we give ArithmeticException so it will desplay Exception in thread
// * "Umashankar" java.lang.ArithmeticException: becouse we changed Thread name.*/
// System.out.println(Thread.currentThread().getName());// Umashankar
// }
// }

// ========================================================================================//

public class ThreadMethod extends Thread {
    public void run() {
        System.out.println("Thread task");
        // System.out.println(Thread.currentThread().getName());//Thread-0
        // Thread.currentThread().setName("krishna");/* change name of the Thread */
        System.out.println(Thread.currentThread().getName());// krishna
    }
    public static void main(String[] args) {
        /* here "Main Thread" create by the jvm and body of the main method execute by
         * "Main Thread".*/
        System.out.println("hello:"+Thread.currentThread().getName());
        Thread.currentThread().setName("ram");/* change name of the Thread */
        System.out.println(Thread.currentThread().getName());

        ThreadMethod tm = new ThreadMethod();
        tm.setName("krishna");
        tm.start();
        /* this Thread created by the programer and it is execute the body of the
         * run()and other method.when we do not provide name of the Thread so jvm
         * provide a thread name like="Thread-0".*/
        System.out.println(Thread.currentThread().isAlive());//true
        System.out.println(tm.isAlive());
        /*it can print true or false both. if it does not go dead state so print true otherwise print false.*/
    }
    
}
