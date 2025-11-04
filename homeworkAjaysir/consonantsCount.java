package homeworkAjaysir;

import java.util.Scanner;

public class consonantsCount {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any String: ");
        String str=sc.nextLine();
        str=str.toLowerCase();
        int consonants=0;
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
                }
                else{
                    consonants++;
                }
            }
        }
        System.out.println("Consonants Count: "+consonants);
    }
}
