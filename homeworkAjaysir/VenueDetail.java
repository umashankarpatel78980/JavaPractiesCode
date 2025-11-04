package homeworkAjaysir;

import java.util.Scanner;

public class VenueDetail {
   
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter venueName , city by sepreated: ");
        String input=sc.nextLine();
        String s[]=input.split(",");
        String venueName=s[0].trim();
        String city=s[1].trim();
        System.err.println("Venue Details:");
        System.out.println("Venue Name: "+venueName);
        System.out.println("City Name: "+city);
    }
}
