package homeworkAjaysir;

import java.util.Scanner;

public class VovelConverUpperCase {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any String: ");
        String str=sc.nextLine();
        str=str.toLowerCase();
        String s="";
        for(int i=0;i<str.length();i++){
            // if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u'){  
            // }
            // else if(str.charAt(i)>='a'&& str.charAt(i)<='z'){
            //     consonants++;
            // }
            // else if(str.charAt(i)>=0 && str.charAt(i)<=9){
                
            // }
            // else{
                
            // }
            if(str.charAt(i)>='a'&& str.charAt(i)<='z'){  
                if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u'){ 
                    String c="";
                     c=c+str.charAt(i); 
                    s=s+c.toUpperCase();
                }
                else{
                   s=s+str.charAt(i);
                }
            }
        }
         System.out.println("convert all vovel into upprr case: "+s);
    }
}
