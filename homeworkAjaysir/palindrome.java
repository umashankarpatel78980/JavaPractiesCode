package homeworkAjaysir;

import java.util.Scanner;

public class palindrome {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the String: ");
        String str=sc.nextLine();
        String s="";
        for(int i=str.length()-1;i>=0;i--){
             s+=str.charAt(i);
        }
        if(str.equalsIgnoreCase(s)){
          System.out.println("Yes, it's a palindrome");
        }
        else{
            System.out.println("it's not a palindrome");
        }
    }
}
