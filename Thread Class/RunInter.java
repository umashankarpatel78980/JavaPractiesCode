import java.lang.*;

public class RunInter implements Runnable {
    public void run() {
        System.out.println("runnable interface");
    }

    public static void main(String ags[]) {
        RunInter r = new RunInter();
        // r.start();
        /*
         * we can not call start() becouse runnable interface not have a start().it
         * has only run().
         */
        // Thread th = new Thread();
        /* when we do not give parameter of thread constructor so it is call run method
         * and after it not call another method becouse it not have any other class.but
         * we call run method of runinter class so we will have to give refrence of
         * runinter class in thread class object constructor.*/
        Thread th = new Thread(r);
        /* it is used for calling of run method of runinter class. */
        th.start();

    }
}
