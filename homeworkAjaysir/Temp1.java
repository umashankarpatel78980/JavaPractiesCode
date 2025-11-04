package homeworkAjaysir;

public class Temp1 {
    public static void main(String[] args) {
        A obj1 = new A(3);
        B obj2 = new B(3);
        C obj3 = new C(3);
    }
}

class A {
    {
        System.out.println("A class instanse block");
    }
    static {
        System.out.println("A class static block");
    }

    A() {
        System.out.println("class A default construter");
    }

    A(int a) {
        System.out.println("class A perameterize construter");
    }
}

class B extends A {
    {
        System.out.println("B class instanse block");
    }
    static {
        System.out.println("B class static block");
    }

    B() {
        System.out.println("class B default construter");
    }

    B(int a) {
        System.out.println("class B perameterize construter");
    }
}

class C extends B {
    {
        System.out.println("C class instanse block");
    }
    static {
        System.out.println("C class static block");
    }

    C() {
        System.out.println("class B default construter");
    }

    C(int a) {
        System.out.println("class B perameterize construter");
    }
}
