import java.lang.*;

// public class ThreadClass1 extends Thread {
// public void run() {
// System.out.println("thread task");
// }
// public static void main(String ags[]) {
// ThreadClass1 th = new ThreadClass1();
// // th.run();
// th.start();
// /*it is directly call run method after internal working of start method.*/
// //th.start();
// /*we can not call again start() after going in dead state.otherwise compile
// show IllegalThreadStateException.*/
// }
// }

/* =================(There are four cases of thread)==================== */
/* (1).performing single task from single thread. */
// public class ThreadClass1 extends Thread {
// public void run() {
// System.out.println("thread task");
// }
// public static void main(String ags[]) {/*(it is a main/first thread created by jvm.)*/
// ThreadClass1 th = new ThreadClass1();/*(it is a second thread created by user).*/
// th.start();
// }
// }

/* ======================================================= */
/* (2).performing single task from multiple thread. */
// public class ThreadClass1 extends Thread {
// public void run() {
// System.out.println("thread task");
// }
// public static void main(String ags[]) {/*(it is a main/first thread created by jvm.)*/
// ThreadClass1 th1 = new ThreadClass1();/*(it is a second thread created by user).*/
// th1.start();
// ThreadClass1 th2 = new ThreadClass1();/*(it is a third thread created by user).*/
// th2.start();
// }
// }

/* ======================================================= */
/* (3).performing multiple task from single thread.= this is case not possible
 * becouse here first task perform complitly after that second task perform
 * .here both task perform at a single time it is not possible so that it is not
 * suitable case.*/
// public class ThreadClass1 {
//     public static void main(String[] args) {
//         MyThread1 mt1 = new MyThread1();
//         mt1.start();
        
//     }
// }
// class MyThread1 extends Thread {
//     public void run() {
//         System.out.println("mythread1");
//     }
// }
// class MyThread2 extends Thread {
//     public void run() {
//         System.out.println("mythread2");
//     }
// }

/* ======================================================= */
/* (4).performing multiple task from multiple thread. */
/*here it is not important that thread execute task sequance vice. it is dependent on jvm , 
algorithm and thread shudular.we can use more than tread and task according our requirment */
public class ThreadClass1 {
    public static void main(String[] args) {
        MyThread1 mt1 = new MyThread1();
        mt1.start();
        MyThread2 mt2 = new MyThread2();
        mt2.start();
    }
}
class MyThread1 extends Thread {
    public void run() {
        System.out.println("mythread1");
    }
}
class MyThread2 extends Thread {
    public void run() {
        System.out.println("mythread2");
    }
}