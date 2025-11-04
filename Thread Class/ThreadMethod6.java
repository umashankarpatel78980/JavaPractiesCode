public class ThreadMethod6 extends Thread {
    /*If A Thread want towait for another thread to complet it's task than we should use join()method. */
    /*=================================("join for other thread")================================ */

    // public void run(){
    //     try{ 
    //         for(int i=1;i<=5;i++){
    //           System.out.println("child thread:"+i);
    //           Thread.sleep(1000);
    //         }
    //     }
    //         catch(InterruptedException e){
    //             System.out.println(e);
    //         }  
        
    // }

    // public static void main(String[] args) throws InterruptedException{
    //     ThreadMethod6 tm = new ThreadMethod6();
    //     tm.start();
    //     tm.join();

    //     try{ 
    //         for(int i=1;i<=5;i++){
    //           //tm.join();
    //           System.out.println("main thread:"+i);
    //           Thread.sleep(1000);
    //         }
    //     }
    //         catch(Exception e){
    //             System.out.println(e);
    //         }  
    // }

/*=================================("join for main thread")================================ */

//     static Thread mainThread;// declare static variable
//     public void run(){
//         try{ 
//             mainThread.join();//join main thread in other thread
//             for(int i=1;i<=5;i++){
//               System.out.println("child thread:"+i);
//               Thread.sleep(1000);
//             }
//         }
//             catch(InterruptedException e){
//                 System.out.println(e);
//             }  
        
//     }

//     public static void main(String[] args) throws InterruptedException{
//         mainThread=Thread.currentThread();//take for refrence of main method
//         ThreadMethod6 tm = new ThreadMethod6();
//         tm.start();
        

//         try{ 
//             for(int i=1;i<=5;i++){
//               System.out.println("main thread:"+i);
//               Thread.sleep(1000);
//             }
//         }
//             catch(Exception e){
//                 System.out.println(e);
//             }  
//     }

/*=================================("real world example")================================ */

    public static void main(String[] args) throws InterruptedException 
    {
            Madical m =new Madical();
            m.start();
            m.join();
            TestDrive t= new TestDrive();
            t.start();
            t.join();
            Officersign os=new Officersign();
            os.start();
    }
}
     class Madical extends Thread{
        public void run(){
            try{ 
          System.out.println("madical test");
          Thread.sleep(2000);
          System.out.println("madical complet");
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }
    class TestDrive extends Thread{
        public void run(){
            try{ 
          System.out.println("test Drive start");
          Thread.sleep(5000);
          System.out.println("test drive complet");
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }  
    }
     class Officersign extends Thread{
        public void run(){
            try{ 
          System.out.println("officer work start");
          Thread.sleep(6000);
          System.out.println("officer work complet");
            }
            catch(InterruptedException e){
                System.out.println(e);
            }
        }
    }