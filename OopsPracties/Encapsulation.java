public class Encapsulation {
    public static void main(String[] args) {
        Employee e = new Employee();
        e.setEmp_id(101, "umashankar");
        System.out.println(e.getEmp_id());
    }
        

    }



class Employee {
    private int emp_id;
      String st ;
    public void setEmp_id(int eid,String s) {
        emp_id = eid;
        st=s;
    }

    public int getEmp_id() {
        System.out.println(st);
        return emp_id;
       
}



}
