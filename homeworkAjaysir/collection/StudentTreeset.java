package homeworkAjaysir.collection;

public class StudentTreeset {
    public static void main(String[] args) {
        Student s1=new Student(1, "ram", 45.5);
        Student s2=new Student(2, "shyam", 50.0);
        Student s3=new Student(3, "radhe", 33.5);
        
    }
}
class Student{
    int sid;
    String sname;
    double smarks;
    public Student(int sid,String sname,double marks){
         this.sid=sid;
         this.sname=sname;
         this.smarks=smarks;
    }
    public int getid(){
        return sid;
    }
    public String getname(){
        return sname;
    }
    public double getmarks(){
        return smarks;
    }
}
