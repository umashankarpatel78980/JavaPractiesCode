public class Threadmethod8 extends Thread {
    public void run(){
    //     /*===================(Interrupted() method)======================= */
        System.out.println(Thread.interrupted());
        /*it is static method so directly call by using thread class.*/
        /*it is used to check wether a thread is interrupted or not. */
        /*interrupted() method clears the  interrupted status from true to false ,if thread is interrupted. */
         /*interrupted() method will change the result if called twice(again) */

        try{
            for(int i=1;i<=5;i++){
                System.out.println(i);
                Thread.sleep(1000);
                System.out.println(Thread.interrupted());
                     /*when we use twice(again)so interrupted change the result.*/
            }
        }
        catch(InterruptedException e){
            System.out.println(e);
        }
    }
    public static void main(String[] args) {
        Threadmethod8 tm =new Threadmethod8();
        tm.start();
        tm.interrupt();
    }


    
    /*===================(Isinterrupted() method)======================= */
//     System.out.println(Thread.currentThread().isInterrupted());
//     /*it is a simple method ,so it is call by using refrence variable of thread class. */
//     /*it is used to check wether a thread is interrupted or not. */
//     /* isinterrupted() method does not clears the  interrupted status from true to false. */
//     /*isinterrupted() method will not change the result if called twice(again) */
//     try{
//         for(int i=1;i<=5;i++){
//             System.out.println(i);
//             Thread.sleep(1000);
//             //System.out.println(Thread.currentThread().isInterrupted());
//                  /*isinterrupted() method will not change the result if called twice(again) */
            
//         }
//     }
//     catch(InterruptedException e){
//         System.out.println(e);
//     }
// }
// public static void main(String[] args) {
//     Threadmethod8 tm =new Threadmethod8();
//     tm.start();
//     tm.interrupt();
// }
 }
