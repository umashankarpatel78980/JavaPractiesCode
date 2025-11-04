public class ThreadMethod5 extends Thread {
    public void run() {
        // Thread.yield();
        /* it is used for stop thread or hint to thread schedular and provide to chance
         * other threads for execution.but it will depend on the thread schedular that 
         * your hint accept or egnore. */
        for (int i = 1; i <= 5; i++) {
            // Thread.yield();
            System.out.println(Thread.currentThread().getName() + i);
        }
    }

    public static void main(String[] args) {
        ThreadMethod5 tm = new ThreadMethod5();
        tm.start();

        Thread.yield();
        /*it is used for stop main thread or hint to thread schedular and provide to
         * chance other threads for execution. but it will depend on the thread schedular 
         * that your hint accept or egnore.(it's provided by java6. but java5 internally used sleep().)*/
        for (int i = 1; i <= 5; i++) {
            // Thread.yield();
            System.out.println(Thread.currentThread().getName() + i);
        }
    }
}
