/*
 1 wap to print "java is awsome" .
 2 wap to print  character 'R' .
 3 wap to print no 1 to 10 .
 4 wap to print float num 11.012 .
 5 wap to print float num 11.11 .
 */
public class InfoNormal {
        public static void main(String args[]){
        // int num=2;
        // System.out.println(num*1);
        // System.out.println(num*2);
        // System.out.println(num*3);
        // System.out.println(num*4);
        // System.out.println(num*5);
        // System.out.println(num*6);
        // System.out.println(num*7);
        // System.out.println(num*8);
        // System.out.println(num*9);
        // System.out.println(num*10);
        
        String username="Umashankar Patel";
        int price1=20;
        int price2=15;
        int qty1=4;
        int qty2=3;
        int price3 = qty1*price1 +  qty2*price2;
        int qty3 = qty1 + qty2;
        
        System.out.println("----------------------------------------");
        System.out.println("---------RESTAURANT BILL:----------");
        System.out.println("your name:"+username);
        System.out.println("Samosa: " +qty1 +" - " +price1+"RS.");
        System.out.println("Coke:   " +qty2 +" - " +price2+"RS.");
        System.out.println("----------------------------------------");
        System.out.println("Total:  " +qty3 +" - " +price3 +"RS."+"             "+ "Welcome");
        System.out.println("----------------------------------------");
        
        
        }
        }