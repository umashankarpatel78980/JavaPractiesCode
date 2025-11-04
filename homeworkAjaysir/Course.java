package homeworkAjaysir;

abstract public class Course {
    String courseName;
    int duration;
    public Course(String courseName,int duration){
         this.courseName=courseName;
         this.duration=duration;
    }
    abstract public void showContent();
    public void displayDetails(){
        System.out.println("Course Name: "+courseName);
        System.out.println("Duration: "+duration);
    }
     public static void main(String[] args) {
        ProgrammingCourse p=new ProgrammingCourse(null, 0, null);
        p.showContent();
        p.displayDetails();
        DesignCourse d=new DesignCourse(null, 0, null);
        d.showContent();
        d.displayDetails();
     }
}
class ProgrammingCourse extends Course{
    String language;
    public ProgrammingCourse(String courseName,int duration,String language){
        super(courseName, duration);
        this.language=language;
    }
    public void showContent(){
        System.out.println("This course covers programming in "+language);
    };
}
class DesignCourse extends Course{
    String tool;
    public DesignCourse(String courseName,int duration,String tool){
        super(courseName, duration);
        this.tool=tool;
    }
    public void showContent(){
        System.out.println("This course focuses on design using  "+tool);
    };
}
