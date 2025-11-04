package homeworkAjaysir.collection;
import java.util.*;


public class Student {
    String name;
    int age;
    int marks;
    public Student(String name,int age,int marks){
       this.name=name;
       this.age=age;
       this.marks=marks;
    }
    public String toString(){
       return "{"+name+","+age+","+marks+"}";
    }
    public static void main(String[] args) {
        List<Student> l = new ArrayList<>();
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter the size of ArrayList:");
        int size = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < size; i++) {
            System.out.println("Enter the data of student " + (i + 1) + " :");
            System.out.println("Enter the name of student:");
            String name = sc.nextLine();
            System.out.println("Enter the age of student:");
            int age = sc.nextInt();
            System.out.println("Enter the marks of student:");
            int marks = sc.nextInt();
            sc.nextLine();
            Student s = new Student(name, age, marks);
            l.add(s);
        }

        for (Student e : l) {
            System.out.println(e);
        }
    }
}
