package homeworkAjaysir;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the detail :");
        System.out.println("Enter the employeeId :");
        int employeeid = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter the firstName :");
        String firstName = sc.nextLine();
        System.out.println("Enter the lastName :");
        String lastName = sc.nextLine();
        System.out.println("Enter the jodTitle :");
        String jodTitle = sc.nextLine();
        Employee e = new Employee(employeeid, jodTitle, firstName, lastName);
        System.out.println("Enter the detail :");
        System.out.println("Name: " + e.getFirstName() + " " + e.getLastName() + "," + e.getJodTitle());
        System.out.println("Employee Id :" + e.getEmployeeId());
    }
}

class person {
    private String firstName;
    private String lastName;

    public person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Override
    public String toString() {
        return "person{" + "firstName=" + firstName + ", lastName=" + lastName + '}';
    }
}

class Employee extends person {
    private int employeeId;
    private String jodTitle;

    public Employee(int employeeId, String jodTitle, String firstName, String lastName) {
        super(firstName, lastName);
        this.employeeId = employeeId;
        this.jodTitle = jodTitle;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setJodTitle(String jodTitle) {
        this.jodTitle = jodTitle;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getJodTitle() {
        return jodTitle;
    }

    @Override
    public String toString() {
        return "Employee{" + "employeeId=" + employeeId + ", jodTitle=" + jodTitle + '}';
    }

}
