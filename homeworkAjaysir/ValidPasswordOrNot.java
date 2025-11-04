package homeworkAjaysir;
import java.util.Scanner;
public class ValidPasswordOrNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Password: ");
        String Password = sc.nextLine();
        int upperCaseCount = 0, lowerCaseCount = 0, numberCount = 0, specialCharCount = 0, spacecount = 0;
        for (int i = 0; i < Password.length(); i++) {
            char ch = Password.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                upperCaseCount++;
            } else if (ch >= 'a' && ch <= 'z') {
                lowerCaseCount++;
            } else if (ch >= '0' && ch <= '9') {
                numberCount++;
            } else if (ch == ' ') {
                spacecount++;
            } else {
                specialCharCount++;
            }
        }
        System.out.println((Password.length() <= 15 && Password.length() >= 8 && upperCaseCount > 0 && lowerCaseCount > 0 && numberCount > 0 
        && specialCharCount > 0 && spacecount == 0) ? Password + " is a valid password" : Password + " is an invalid password");
        // if ((Password.length() <= 15 && Password.length() >= 8) && (upperCaseCount > 0 && lowerCaseCount > 0)
        //         && (numberCount > 0) && (specialCharCount > 0) && (spacecount == 0)) {
        //     System.out.println(Password + " is a valid password");
        // } else {
        //     System.out.println(Password + " is a invalid password");
        // }
        
    }
}
