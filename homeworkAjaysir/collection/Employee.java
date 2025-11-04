package homeworkAjaysir.collection;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Employee {
    private String employeeName;
    private int employeeId;
    private String employeeDepartment;

    public Employee(String employeeName, int employeeId, String employeeDepartment) {
        this.employeeName = employeeName;
        this.employeeId = employeeId;
        this.employeeDepartment = employeeDepartment;
    }

    public String getName(){
        return employeeName;
    }
    public int getid(){
        return employeeId;
    }
    public String getDepartment(){
        return employeeDepartment;
    }

    public String toString() {
        return "Employee {" + employeeName + "," + employeeId + "," + employeeDepartment + "}";
    }

    public static void main(String[] args) {
        List<Employee2> l = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of ArrayList:");
        int size = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < size; i++) {
            System.out.println("Enter the data of employee " + (i + 1) + " :");
            System.out.println("Enter the name of employee:");
            String employeeName = sc.nextLine();
            System.out.println("Enter the id of employee:");
            int employeeId = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter the Department of employee:");
            String employeeDepartment = sc.nextLine();
            Employee2 e = new Employee2(employeeName, employeeId, employeeDepartment);
            l.add(e);
        }

        for (Employee2 e : l) {
            System.out.println(e);
        }
    }
}
