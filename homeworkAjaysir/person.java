package homeworkAjaysir;
import java.util.Objects;

public class person {
    int id;
    String name;
    double salary;
    public person(int id,String name,double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
    public void setid(int id){
       this.id=id;
    }
    public void setname(String name){
        this.name=name;
    }
    public void setsalary(double salary){
        this.salary=salary;
    }
    public int getid(){
        return id;
    }
     public String getname(){
        return name;
    }
    public double getsalary(){
        return salary;
    }
    public String toString(){
        return id+","+name+","+salary;
    }
    public boolean equals(person p){
        return this.id==p.id && this.name.equals(p.name)&&this.salary==p.salary;
    }
    public int hashCode(){
        return Objects.hash(name);
    } 
    public static void main(String[] args) {
        person p=new person(100, "umashankar",25000);
        // System.out.println(p.toString());//homeworkAjaysir.person@36baf30c
        // System.out.println(p);//homeworkAjaysir.person@36baf30c
        System.out.println(p);//100,umashankar,25000.0
        System.out.println(p.toString());//100,umashankar,25000.0

        //person p1=new person(101, "umashankarpatel", 22000);
        person p1=new person(100, "umashanka", 25000);
        //System.out2.println(p.equals(p1));//false
        //System.out.println(p.equals(p1));//false if both object value differnt
        System.out.println(p.equals(p1));//true if both object value same

        // System.out.println(p.hashCode());//1418481495
        // System.out.println(p1.hashCode());//303563356
        // person p2=p1;
        // System.out.println(p2.hashCode());//303563356
        System.out.println(p.hashCode());//1376308019
        System.out.println(p1.hashCode());//1376308019
        
    }
}
            