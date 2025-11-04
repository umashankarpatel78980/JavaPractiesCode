package homeworkAjaysir;

public class LibraryManagement {
    public static void main(String[] args) {
        LibraryOperations lo=new Student(); 
        lo.issueBook();
        lo.returnBook();
        LibraryOperations lo1=new Teacher(); 
        lo1.issueBook();
        lo1.returnBook();
    }
}
interface LibraryOperations {
    void issueBook();
    void returnBook();
}
class Student implements LibraryOperations{
    public void issueBook(){
        System.out.println("student class issueBook method");
    }
    public void returnBook(){
        System.out.println("student class returnBook method");
    }
}
class Teacher implements LibraryOperations{
    public void issueBook(){
        System.out.println("Teacher class issueBook method");
    }
    public void returnBook(){
        System.out.println("Teacher class returnBook method");
    }
}