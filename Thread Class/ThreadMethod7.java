public class ThreadMethod7 extends Thread {
    /*===(It is used to interrupt an execution thread.)=== */
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println(i);
                 Thread.sleep(2000);
                /*interrupt() method will only work when the thread is in sleeping or waitting
                 * state. if a therad is not a sleeping and waitting state then calling on
                 * interrupted() will perform normal behaviour.*/
                /* when we do not used sleep method so thread will not go in catch block
                 * .continue will perform own task.*/
            }
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) //throws InterruptedException 
    {
        /*when we use interrupt() method if throws an exeception interruptExeception .*/ 
        ThreadMethod7 tm = new ThreadMethod7();
        tm.start();
       // tm.interrupt();/* it is uesd for send thread in interruptted mode. */
    }
}
