package homeworkAjaysir;

import java.util.Scanner;

public class checkSpecialChar {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any String: ");
        String str =sc.nextLine();
        int count=0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='$'||str.charAt(i)=='@'||str.charAt(i)=='#') count++;
        }
            if(count>0) System.out.println("present special characters($, @, #) in String");            
            else System.out.println("not present Special charater in String");
    }
}
