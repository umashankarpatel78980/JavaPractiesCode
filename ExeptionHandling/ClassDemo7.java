public class ClassDemo7 {
     static void show2() {
      System.out.println(10 / 0);
        //     try{ 
        // System.out.println(10 / 0);
        // }
        // catch(ArithmeticException e){
        //     System.out.println("softweres");
        // }    System.out.println("softw-3");
        
         System.out.println("softw-4");
     }

    // static void show1() {
    // System.out.println("softw-2");
    // show2();
    // System.out.println("softw-5");
    // }
    static void show1() {
        System.out.println("softw-2");
    try{ 
        show2();
        }
        catch(ArithmeticException e){
            System.out.println("softwere");
        }
        System.out.println("softw-5");
    }
    public static void main(String[] args) {
        System.out.println("softw-1");
        show1();
        System.out.println("softw-6");
    }
}
