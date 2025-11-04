package homeworkAjaysir;

import java.util.Scanner;

public class convert1stCharWorld {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any String: ");
        String str=sc.nextLine();
        str=str.toLowerCase();
        String s="";
        s=str.substring(0, 1).toUpperCase();
        for(int i=1;i<str.length();i++){
            if(str.charAt(i)==' '){
              String ch="";
              ch=ch+str.charAt(i+1);
              s=s+" "+ch.toUpperCase();
              i++;
            }
            else{
                s=s+str.charAt(i);
            }
        }
        System.out.println(s);
    }
}
