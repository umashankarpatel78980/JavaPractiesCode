package homeworkAjaysir.collection;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class product {
    int pid;
    String pname;
    double pprice;
    String plocation;

    public product(int pid, String pname, double pprice, String plocation) {
        this.pid = pid;
        this.pname = pname;
        this.pprice = pprice;
        this.plocation = plocation;
    }

    public void setid(int pid) {
        this.pid = pid;
    }
    public int getid() {
        return pid;
    }

    public void setname(String pname) {
        this.pname = pname;
    }
    public String getname() {
        return pname;
    }

    public void setprice(double pprice) {
        this.pprice =pprice;
    }
    public double getprice() {
        return pprice;
    }

    public void setlocation(String plocation) {
        this.plocation =plocation;
    }
    public String getlocation() {
        return plocation;
    }

    public String toString(){
         return pid+","+pname+","+pprice+","+plocation;
    }
    public static void main(String[] args) {
        product p1=new product(101, "mobail", 15000, "indore");
        product p2=new product(102, "leptop" , 70000, "pune");
        product p3=new product(103, "iphone", 60000, "bhopal");
        product p4=new product(104, "teblet", 35000, "dewas");
        product p5=new product(105, "ipad", 29000, "khandwa");
        List<product> l=new ArrayList<product>();
        l.add(p1);
        l.add(p2);
        l.add(p3);
        l.add(p4);
        l.add(p5);
        for(product p:l){
            System.out.println(p);
        }
        System.out.println("-------------------------");
        ListIterator <product>lit=l.listIterator();
        while(lit.hasNext()){
            System.out.println(lit.next());
        }
        System.out.println("-------------------------");
        ListIterator <product>lit1=l.listIterator();
        while(lit1.hasNext()){
            product p=(product)lit1.next();
           if(p.getprice()>50000){
                System.out.println(p);
            }
        }
    }
}
