package java8Feacture;
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class streamApi {
    public static void main(String[] args) {
        ArrayList<Integer> i=new ArrayList<>();
        i.add(10);
        i.add(11);
        i.add(18);
        i.add(21);
        i.add(31);
        i.add(17);
        System.out.println(i);

        List<Integer> l1=i.stream().filter(x->x%2==1).collect(Collectors.toList());
        System.out.println(l1);
        Long c=i.stream().filter(x->x%2==1).count();
        System.out.println(c);
        List<Integer> l2=i.stream().map(x->x+10).collect(Collectors.toList());
        System.out.println(l2);
        List<Integer> l3=i.stream().filter(x->x%2==0).map(y->y*y).collect(Collectors.toList());
        System.out.println(l3);
        List<Integer> l4=i.stream().sorted().collect(Collectors.toList());
        System.out.println(l4);
        // List<Integer> l5=i.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        // System.out.println(l5);

        // Stream<Integer> s=i.stream();
        // Predicate<Integer> p= x->x%2==1;
        Student s1=new Student("abhi",20,40.0);
        Student s2=new Student("ajay",17,80.0);
        Student s3=new Student("rahul",20,30.0);
        Student s4=new Student("rohit",18,20.0);
        Student s5=new Student("abhay",19,50.0);
        ArrayList<Student> s=new ArrayList<>();
        s.add(s1);
        s.add(s2);
        s.add(s3);
        s.add(s4);
        s.add(s5);
        System.out.println(s);
        List<Student> l5=s.stream().filter(x->x.getMarks()>33).collect(Collectors.toList());
        System.out.println(l5);

    }
}

 class Student{
    String name;
    int age;
    double m;
    public Student(String name,int age,double m){
        this.name=name;
        this.age=age;
        this.m=m;
    }
    public double getMarks(){
        return m;
    }
    public String toString(){
        return name+" "+age+" "+m;
    }
}
