public class ThreadMethod2 extends Thread {
    public void run() {

        System.out.println("child Thread");
        System.out.println("dy defalt priority by jvm:" + Thread.currentThread().getPriority());
        /*
         * if we do not give priorite of other thread so by default jvm provied perent
         * thread priorite value .
         */
        Thread.currentThread().setPriority(MAX_PRIORITY);
        System.out.println("thread task:" + Thread.currentThread().getPriority());
    }

    public static void main(String[] args) {
        System.out.println("dy defalt priority by jvm:" + Thread.currentThread().getPriority());
        /*
         * if we do not give priorite of main thread so by default jvm give priorite
         * value 5.
         */
        Thread.currentThread().setPriority(3);
        System.out.println("new priority :" + Thread.currentThread().getPriority());
        /*
         * Thread.currentThread().setPriority(0);//Exception in thread "main"
         * java.lang.IllegalArgumentException
         * Thread.currentThread().setPriority(11);//Exception in thread "main"
         * java.lang.IllegalArgumentException
         * Thread.currentThread().setPriority(MAXIMUM_PRIORITY);//Exception in thread
         * "main" java.lang.IllegalArgumentException
         */
        ThreadMethod2 tm= new ThreadMethod2();
        tm.setPriority(MIN_PRIORITY);
        tm.start();
    }
}
/*
 * (1).jvm provide the priority to each thread & according to these priority jvm
 * allocate the processor.high priority thread get the first processor.
 * (2).priority are represent in this form of integer value which range from
 * 1-10.(MIN_PRIORITY=1,NORM_PRIORITY=5,MAX_PRIORITY=10,2,3,4,6,7,8,9).otherwise
 * it will throw illegalargumentexception .
 * (3).method=setpriority(integer value),getpriority().
 * (4).nature default= priority are inherite from thread .
 * (5).by default main thread priority is=5.
 * (6).concept of the priority depend on the plateform.in which window do not
 * support priority.
 * (7).if more thread have same value so its depeand on the jvm that jvm will
 * provided first processor.
 */
