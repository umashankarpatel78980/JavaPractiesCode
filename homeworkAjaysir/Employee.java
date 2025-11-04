package homeworkAjaysir;

public class Employee {
    public void calculateSalary() {
        System.out.println("Base salary calculation for Employee.");
    }

    public static void main(String[] args) {
        Employee[] employees = {
                new Manager(),
                new Developer(),
                new Employee()
        };
        for (Employee emp : employees) {
            emp.calculateSalary();
        }
    }
}

class Manager extends Employee {
    public void calculateSalary() {
        System.out.println("Salary calculation for Manager with bonus.");
    }
}

class Developer extends Employee {
    public void calculateSalary() {
        System.out.println("Salary calculation for Developer based on hours worked.");
    }
}
