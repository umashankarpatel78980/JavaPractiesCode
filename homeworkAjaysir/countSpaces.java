package homeworkAjaysir;

import java.util.Scanner;

public class countSpaces {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter any String: ");
        String str=sc.nextLine();
        int count=0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==' ') count++;      
        }
        System.out.println("Output: "+count+" spaces available.");
    }
}
