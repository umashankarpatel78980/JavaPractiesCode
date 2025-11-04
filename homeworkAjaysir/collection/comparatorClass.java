package homeworkAjaysir.collection;


import java.util.Set;
import java.util.TreeSet;

public class comparatorClass {
    public static void main(String[] args) {
    //     Set <Integer> s2= new TreeSet<>();
    //     s2.add(20);
    //     s2.add(22);
    //     s2.add(10);
    //     s2.add(12);
    //     s2.add(23);
    //    System.out.println(s2);
    //     Set <Integer> s= new TreeSet<>(new mySorting());
    //     s.add(20);
    //     s.add(22);
    //     s.add(10);
    //     s.add(12);
    //     s.add(23);
    //    System.out.println(s);
    //    Set <String> s1= new TreeSet<>();
    //     s1.add("ram");
    //     s1.add("shyam");
    //     s1.add("radhe");
    //     s1.add("sanu");
    //     s1.add("sonu");
    //    System.out.println(s1);
    //    Set <String> s3= new TreeSet<>(new mySorting1());
    //     s3.add("ram");
    //     s3.add("shyam");
    //     s3.add("radhe");
    //     s3.add("sanu");
    //     s3.add("sonu");
    //    System.out.println(s3);
    //    Set <Double> s4= new TreeSet<>();
    //     s4.add(10.3);
    //     s4.add(10.0);
    //     s4.add(10.5);
    //     s4.add(10.7);
    //     s4.add(11.0);
    //    System.out.println(s4);
    //    Set <Double> s5= new TreeSet<>(new mySorting2());
    //     s5.add(10.3);
    //     s5.add(10.0);
    //     s5.add(10.5);
    //     s5.add(10.7);
    //     s5.add(11.0);
    //    System.out.println(s5);
       
       Employee e1=new Employee(1, "ram", 10000);
       Employee e2=new Employee(2, "radhe",20000);
       Employee e3=new Employee(3, "shyam", 30000);
       Employee e4=new Employee(4, "hari", 40000);
       Employee e5=new Employee(5, "ram", 50000);
       Set <Employee> s6= new TreeSet<Employee>();
        s6.add(e1);
        s6.add(e2);
        s6.add(e3);
        s6.add(e4);
        s6.add(e5);
       System.out.println(s6);
    //    Set <Employee> s7= new TreeSet<>(new Employee());
    //    s7.add(e1);
    //    s7.add(e2);
    //    s7.add(e3);
    //    s7.add(e4);
    //    s7.add(e5);
    //   System.out.println(s7);
    }
}
// class mySorting implements Comparator<Integer>{
//     public int compare(Integer i1,Integer i2){
//         return -i1.compareTo(i2);
//     }
// }
// class mySorting1 implements Comparator<String>{
//     public int compare(String s1,String s2){
//         return -s1.compareTo(s2);
//     }
// }
// class mySorting2 implements Comparator<Double>{
//     public int compare(Double d1,Double d2){
//         return -d1.compareTo(d2);
//     }
// }
class Employee implements Comparable<Employee>{
    int eid;
    String ename;
    double esalary;
    public Employee(int eid,String ename,double esalary){
         this.eid=eid;
         this.ename=ename;
         this.esalary=esalary;
    }
    public void seteid(int eid){
        this.eid=eid;
    }
    public void setename(String ename){
        this.ename=ename;
    }
    public void setesalary(double esalary){
        this.esalary=esalary;
    }
    public int geteid(){
        return eid;
    }
    public String getename(){
        return ename;
    }
    public double getesalary(){
        return esalary;
    }
    public String toString(){
        return eid+" "+ename+" "+esalary;
    }
    public int compareTo(Employee e1){
        if(this.geteid() < e1.geteid()){
            return +1;
        }
        else if (this.geteid() > e1.geteid()){
            return -1;
        }
        else
        return 0;
    }
}

