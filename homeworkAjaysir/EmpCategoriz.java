package homeworkAjaysir;

import java.util.Scanner;

public class EmpCategoriz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter detail:");
        System.out.println("Enter employee id:");
        int empId = sc.nextInt();
        System.out.println("Enter salary:");
        float salary = sc.nextFloat();

        EmployeeLevel e1 = new EmployeeLevel(empId, salary);
        System.out.println("Employee Details:");
        System.out.println(e1.getEmpId());
        System.out.println(e1.getSalary());
        System.out.println(e1.getLevel());
    }
}

class Employee {
    private int empId;
    private float salary;

    public Employee(int empId, float salary) {
        this.empId = empId;
        this.salary = salary;
    }

    public int getEmpId() {
        return empId;
    }

    public float getSalary() {
        return salary;
    }

    public String toString() {
        return empId + "\n" + salary;
    }
}

class EmployeeLevel extends Employee {
    public EmployeeLevel(int empId, float salary) {
        super(empId, salary);
    }

    public int getLevel() {
        return getSalary() > 100 ? 1 : 2;
    }

    public String toString() {
        return super.toString() + "\n" + getLevel();
    }
}
