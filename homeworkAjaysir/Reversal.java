package homeworkAjaysir;

import java.util.Scanner;

public class Reversal {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str=sc.nextLine();
        String s="";
        for(int i=str.length()-1;i>=0;i--){
            s+=str.charAt(i);
        }
        System.out.println("Output: "+s);
    }
}
