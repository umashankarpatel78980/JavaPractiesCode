package homeworkAjaysir;

import java.util.Scanner;

public class removeSpace {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any String: ");
        String str=sc.nextLine();

        str=str.replaceAll(" ","");
        System.out.println("Output: "+str);

        String s="";
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==' ') s=s+"";
            else s=s+str.charAt(i);           
        }
        System.out.println("Output: "+s);
    }
}
