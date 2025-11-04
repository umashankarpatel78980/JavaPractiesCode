package homeworkAjaysir;

import java.io.PrintStream;
import java.util.Scanner;

public class ManageEmpRecorde {
   public static void main(String[] var0) {
      Scanner sc = new Scanner(System.in);
      System.out.println(" Enetr Employee Details:");
      System.out.println("enter employee firstName:");
      String firstName = sc.nextLine();
      System.out.println("enter employee lastName:");
      String lastName = sc.nextLine();
      System.out.println("enter employee id:");
      int id = sc.nextInt();
      sc.nextLine();
      System.out.println("enter employee jobTitle:");
      String jobTitle = sc.nextLine();
      Employee e = new Employee(firstName, lastName, id, jobTitle);
      System.out.println("Employee Details:");
      System.out.println("Name: " + e.getFirstName() + " " + e.getLastName() + "," + e.getJobTitle());
      System.out.println("Employee ID:" + e.getEmployeeId());
   }
}

class person {
   private String firstName;
   private String lastName;

   public person(String var1, String var2) {
      this.firstName = var1;
      this.lastName = var2;
   }

   public String getFirstName() {
      return this.firstName;
   }

   public String getLastName() {
      return this.lastName;
   }

   public String toString() {
      return this.firstName + "\n" + this.lastName;
   }
}

class Employee extends person {
   private int employeeId;
   private String jobTitle;

   public Employee(String var1, String var2, int var3, String var4) {
      super(var1, var2);
      this.employeeId = var3;
      this.jobTitle = var4;
   }

   public String getJobTitle() {
      return this.jobTitle;
   }

   public int getEmployeeId() {
      return this.employeeId;
   }

   public String toString() {
      String var10000 = super.toString();
      return var10000 + "\n" + this.employeeId + "\n" + this.jobTitle;
   }
}
