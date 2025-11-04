public class ThreadMethod4 extends Thread {
    /*
     * SLEEP METHOD IS A STATIC METHOD. SO WE CAN USE IT DIRECTLY WITH THREAD CLASS
     */

    /* ==================(1."create object")====================== */
    /* in which we can use try/catch keyword but can't use throws keyword */

    // public void run(){
    // for(int i=1;i<=5;i++) {
    // Thread.sleep(2000);
    /*
     * if we call directly so it will throw exception problem
     * that" Unhandled exception type InterruptedException".
     */
    // try{
    // Thread.sleep(2000);
    // /*it is used for stop current running thread of our program for milli
    // seconds.and here we can't
    // provide nagetive milli seconds otherwise it is throw illegalargumentexception
    // */
    // System.out.println(i);
    // }
    // catch(InterruptedException e){
    // System.out.println(e);
    // }
    // }
    // }
    // public static void main(String[] args) {
    // ThreadMethod4 tm =new ThreadMethod4();
    // tm.start();
    // }

    /* ==================(2."without create object")====================== */
    /* in which we can use try/catch and throws both keyword */

    // public static void main(String[] args){
    // for (int i = 1; i <= 5; i++) {
    // try{
    // Thread.sleep(5000);
    // /* it is used for stop current running thread of our program for milli
    // seconds .*/
    // System.out.println(i);
    // }
    // catch(InterruptedException e){
    // System.out.println(e);
    // }
    // }
    // }

    /* ==================(3."using throw keyword")====================== */
    // public static void main(String[] args) throws InterruptedException {
    //     for (int i = 1; i <= 5; i++) {
    //         Thread.sleep(5000);
    //         System.out.println(i);
    //     }
    // }

     /* ==================(4."creating multiple thread")====================== */
     public void run(){
         for(int i=1;i<=5;i++) {
            try{
                Thread.sleep(2000);
                System.out.println(i+":"+Thread.currentThread().getName());
            }
         catch(InterruptedException e){
              System.out.println(e);
            }
        }
    }
    public static void main(String[] args) {
         ThreadMethod4 tm1 =new ThreadMethod4();
         tm1.start();// all thread execute randomly execute at a same time
        // tm1.run();// fist of all execute all task

         ThreadMethod4 tm2 =new ThreadMethod4();
         tm2.start();//all thread execute randomly execute at a same time
        // tm2.run();// after thread-0 execute all task

         ThreadMethod4 tm3 =new ThreadMethod4();
         tm3.start();//all thread execute randomly execute at a same time
        // tm3.run();// after thread-1 execute all task
    }
    /* we shoudn't use run() method. only use start() for multiplethread.because methods not suitable for execute multiple task at a single time.so  start() of multithreading is suitable */

}
/*
 * sleep() method important points
 * 1. If the value of milliseconds is negative then "IllegalArgumentException"
 * is thrown.
 * 2. If the value of nanoseconds is not in the range 0-999999 then
 * "IllegalArgumentException" is thrown.
 * 3. Whenever we want to use the sleep() method we also need to handle the
 * "InterruptedException". If we will not handle it, the JVM will show a
 * compilation error.
 * 4. When any thread is sleeping and if any other thread interrupts it, then it
 * throws "InterruptedException".
 * 5. The sleep() method always pauses the current thread execution. When the
 * JVM finds the sleep() mart method in code, it checks that which thread is
 * running and pause the execution of thread.
 * 6. When we use sleep() method to pause the execution of thread. the thread
 * scheduler assigns the CPU to another thread if any thread exists. So, there
 * is no guarantee that the thread wakes up exactly after the time specified in
 * sleep() method. It totally depends on the thread scheduler.
 * 7. While the thread is sleeping, it doesn't lose any locks or monitors that
 * it had acquired before sleeping.
 */