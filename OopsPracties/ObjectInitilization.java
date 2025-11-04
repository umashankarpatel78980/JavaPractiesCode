public class ObjectInitilization {

    public static void main(String args[]) {

        // -------by using variable-------
        Animal buzo = new Animal();
        buzo.color = "black";
        buzo.age = 5;
        System.out.println(buzo.color + " " + buzo.age);

        // -------by using method-------
        Birds sp = new Birds();
        sp.iniobj("black", 10);
        System.out.println(sp.color + " " + sp.age);

        // --------by using constructor------------
        Employee e1 = new Employee("umashankar", 101);
        System.out.println(e1.name + " " + e1.emp_id);
    }

}

// --------by using variable------------
class Animal {
    String color;
    int age;
}
// --------by using method------------

class Birds {
    String color;
    int age;

    public void iniobj(String s, int a) {
        color = s;
        age = a;
    }
}

// --------by using constructor------------
class Employee {
    String name;
    int emp_id;

     Employee(String name, int emp_id) {
        this.name = name;
        this.emp_id = emp_id;
    }
}
