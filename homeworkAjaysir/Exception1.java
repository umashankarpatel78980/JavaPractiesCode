package homeworkAjaysir;
import java.util.Scanner;

public class Exception1 {
    int N1;
    int N2;
    public Exception1(int N1,int N2){
         this.N1=N1;
         this.N2=N2;
    }
    public void A(){
        System.out.println(N1/N2);
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of N1 and N2:");
        int N1=sc.nextInt();
        int N2=sc.nextInt();
        Exception1 d=new Exception1(N1, N2);
        try{
            d.A();
        }catch(ArithmeticException a){
            System.out.println("java.lang.ArithmeticException");
        }
    }
}
