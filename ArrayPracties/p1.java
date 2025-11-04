import java.util.Arrays;

public class p1 { 
    public static void main(String[] args) {
         String str1="lpsten";
         String str2="silent";
         boolean status=true;
         if(str1.length()==str2.length()){
            str1=str1.toLowerCase();
            str2=str2.toLowerCase();
            char s1[]=str1.toCharArray();
            char s2[]=str2.toCharArray();
            Arrays.sort(s1);
            Arrays.sort(s2);
            status=Arrays.equals(s1, s2);
         }
         else
            status=false;
         
            if(true)
                System.out.println("anagram");
            
            else
                System.out.println("not anagram");
            
         }
         
    }

