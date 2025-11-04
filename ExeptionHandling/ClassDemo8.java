public class ClassDemo8 {
    public static void main(String[] args) {
        System.out.println("softw-1");
        B.show1();
        System.out.println("softw-6");
    }
}

class A {
    static void show2() {
        System.out.println("softw-3");
        System.out.println(10 / 0);
        System.out.println("softw-4");
    }
}
 class B {
    static void show1() {
        System.out.println("softw-2");
        A.show2();
        System.out.println("softw-5");
    }
}
