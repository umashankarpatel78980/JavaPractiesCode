// package homeworkAjaysir.collection;

import java.util.Set;
import java.util.TreeSet;

public class Employeecom {
    public static void main(String[] args) {
        Employee2 e1 = new Employee2(1, "ram", 10000);
        Employee2 e2 = new Employee2(2, "radhe", 20000);
        Employee2 e3 = new Employee2(3, "shyam", 30000);
        Employee2 e4 = new Employee2(4, "hari", 40000);
        Employee2 e5 = new Employee2(5, "ram", 50000);

        Set<Employee2> s6 = new TreeSet<>(); // Sorted by Employee ID
        s6.add(e1);
        s6.add(e2);
        s6.add(e3);
        s6.add(e4);
        s6.add(e5);

        System.out.println(s6);
    }
}

class Employee2 implements Comparable<Employee2> {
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
    public int compareTo(Employee2 e1) {
        return Integer.compare(this.eid, e1.eid);
    }
}