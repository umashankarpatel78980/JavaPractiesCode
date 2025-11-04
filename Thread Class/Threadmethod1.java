public class Threadmethod1 extends Thread {
    public void run() {
        if (Thread.currentThread().isDaemon()) {
            System.out.println("Daemon Thread");// true
            /* It was a child thread before daemon Thread creation. */
        } else {
            System.out.println("child Thread");// false
            /* It is a Daemon thread after daemon Thread creation. */
        }
    }

    public static void main(String[] args) {
       
       /* it is not possible.we can not create daemon thread of main method. otherwise it is throw
         * exception "in thread "main" java.lang.IllegalThreadStateException".*/
        // Thread.currentThread().setDaemon(true);

        /* if we do not give main body execution part so it is not give any output.when
         * main thread will not do any work until daemon thread not provide srvice.*/
        // System.out.println("main thread");
        System.out.println(Thread.currentThread().isDaemon());
        System.out.println("main thread");
        Threadmethod1 tm = new Threadmethod1();
        tm.setDaemon(true);/*daemon Thread create before start().*/
        tm.start();
       // dt.setDaemon(true);
        /* we can not create daemon thread after start(). otherwise it is throw
         * exception "in thread "main" java.lang.IllegalThreadStateException".*/
    }
}
/*   ===(Daemon thread is a thread those run other thread background.which provide a service other thread.)===
*  (1).Daemon thread life: It's life depend on the other thread.
 * (2).Daemon nuture: Demon thread inherite the nuture /property from it's parent thread.
 * (3).most of time Daemon thread has low or equal priority .but we can change it according to our need.  
 * (4).jvm role: it is depend on the simple thread until simple thread run till now jvm do own work and when
 *  simple thread go dead state so jvm also shutdown automatacly.it is not depen on the deamon thread.
 */