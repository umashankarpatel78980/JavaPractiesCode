package homeworkAjaysir;

import java.util.Scanner;

public class Exception2 {
    int number;
    public static void main(String[] args)throws Exception2 {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of N1 and N2:");
        int number=sc.nextInt();
        if(number==0){
            throw new Exception2("ArithmeticException" );
        }else if(number>7){
            throw new Exception2("IllegalArgumentException");
        }else{
            System.out.println(number);
        }
    }
}
