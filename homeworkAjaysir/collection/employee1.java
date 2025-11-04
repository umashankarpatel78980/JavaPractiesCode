package homeworkAjaysir.collection;

import java.util.Set;
import java.util.TreeSet;

public class employee1 {
    public static void main(String[] args) {
        Employee e1 = new Employee(1, "ram", 10000);
        Employee e2 = new Employee(2, "radhe", 20000);
        Employee e3 = new Employee(3, "shyam", 30000);
        Employee e4 = new Employee(4, "hari", 40000);
        Employee e5 = new Employee(5, "ram", 50000);

        Set<Employee> s6 = new TreeSet<>();
        s6.add(e1);
        s6.add(e2);
        s6.add(e3);
        s6.add(e4);
        s6.add(e5);

        System.out.println(s6);
    }
}

class Employee2 implements Comparable<Employee> {
    int eid;
    String ename;
    double esalary;

    public Employee2(int eid, String ename, double esalary) {
        this.eid = eid;
        this.ename = ename;
        this.esalary = esalary;
    }

    public int getEid() {
        return eid;
    }

    public String getEname() {
        return ename;
    }

    public double getEsalary() {
        return esalary;
    }

    @Override
    public String toString() {
        return eid + " " + ename + " " + esalary;
    }

    @Override
    public int compareTo(Employee e1) {
        return Integer.compare(this.eid, e1.eid); 
    }
}
