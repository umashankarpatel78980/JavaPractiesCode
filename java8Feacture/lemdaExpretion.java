package java8Feacture;

import homeworkAjaysir.palindrome;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

// @FunctionalInterface
// interface sum{
//     void add(int a, int b);
// }
public class lemdaExpretion {
    public static void main(String[] args) {

        // sum s = (a,b)->System.out.println(a+b);
        // s.add(10, 20);

        // public void show(){
        // System.out.println("hello");
        // }
        // ()->System.out.println("hello");

        // public int add(int a, int b) {
        // return a + b;
        // }
        // (a,b)->a+b;

        // public int length(String s) {
        // return s.length();
        // }
        // (s)->s.length();

        @FunctionalInterface
        interface show{
        // only one abstract method inside the functional interface
        void show();

        // 1.8 version we can write default method inside the functional interface
        // if we want to add new methode in our code without distrubing whole the
        default void show1(){
        System.out.println("default");
        }

        // 1.8 version we can write static method inside the functional interface
        // if we want to add new methode without the creating object and making our
        // code light wighted
        static void show2(){
        System.out.println("static");
        }

        // 1.9 version we can write private method inside the functional interface
        private void show3(){
        System.out.println("private");
        }
        }

        //function
        Function <Integer,Integer> f1 = (a)->a*a;
        System.out.println(f1.apply(10));
        Function <String,String> f = (s)->s.toUpperCase();
        System.out.println(f.apply("hello"));

        // student
        Function<Student, String> f = y -> {
            int marks = y.getMarks();
            String grade = "";
            if (marks > 80) {
                grade = "A";
            } else if (marks > 60) {
                grade = "B";
            } else if (marks > 50) {
                grade = "C";
            } else {
                grade = "D";
            }
            return grade;
        };

        Student s1[] = {
            new Student(1, "ajay", 34),
            new Student(2, "ram", 55),
            new Student(3, "shyam", 64),
            new Student(4, "gopal", 82)
        };

    for (Student s : s1) {
        System.out.println(s.getRollno()+" "+s.getName()+" "+s.getMarks());
        // System.out.println(s.getRollno());
        // System.out.println(s.getName());
        // System.out.println(s.getMarks());
        System.out.println(f.apply(s)); 
    }

    // consumer
    Consumer <String>  c1 = (s) -> System.out.println(s);
    c1.accept("welcome");

    Consumer <Student>  c2 = (s) -> {
        System.out.println(s.getRollno()+" "+s.getName()+" "+s.getMarks());
        System.out.println(f.apply(s)); 
    };
    Predicate<Integer> p1 = (a) -> a>40;
    for (Student s : s1) {
        if(p1.test(s.getMarks()))
        c2.accept(s);
    }


    // Predicate<String> p2 = (n) -> n.startsWith("a");
    // for (String s : s1) {
    //     if(p2.test(s.getName()))
    //    c2.accept(s);
    // }
}
}

class Student {
    int rollno;
    String name;
    int marks;

    public Student(int rollno, String name, int marks) {
        this.rollno = rollno;
        this.name = name;
        this.marks = marks;
    }

    public int getRollno() {
        return rollno;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    public String toString() {
        return rollno + " " + name + " " + marks;
    }
}
