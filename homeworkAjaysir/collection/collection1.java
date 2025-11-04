package homeworkAjaysir.collection;
import java.util.*;

public class collection1 {
    int id;
    String name;
    double salary;

    // Constructor 
        public collection1(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Getters and setters 
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    // toString method 
    @Override
    public String toString() {
        return "{" + "id=" + id + ", name=" + name + ", salary=" + salary + '}';
    }

    // Main method 
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        // number of employees
        System.out.println("Enter size of ArrayList:");
        int size = sc.nextInt();
        
        List<collection1> e = new ArrayList<>(size); 

        for (int i = 0; i < size; i++) {
            System.out.println("Enter employee "+(i+1)+" details:");

            System.out.println("Enter employee id:");
            int id = sc.nextInt();

            System.out.println("Enter name:");
            sc.nextLine(); 
            String name = sc.nextLine();

            System.out.println("Enter salary:");
            double salary = sc.nextDouble();

            collection1 employee = new collection1(id, name, salary);
            e.add(employee);
        }

        // Display all employee
        System.out.println("\n Employee Details:");
        for (collection1 employee : e) {
            System.out.println(employee);
        }
    }
}


