package homeworkAjaysir;

import java.util.Scanner;

public class vowelsConsonants {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any String: ");
        String str=sc.nextLine();
        int vowelCount=0;
        int consonants=0;
        int symbol=0;
        int number=0;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u'){
                vowelCount++;
            }
            else if(str.charAt(i)>='a'&& str.charAt(i)<='z'){
                consonants++;
            }
            else if(str.charAt(i)>=0 && str.charAt(i)<=9){
                number++;
            }
            else{
                symbol++;
            }
        }
        System.out.println("Vowels: "+vowelCount+", Consonants: "+consonants+" Numbers: "+number+", Symbols: "+symbol);
    }
}
