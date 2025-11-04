public class StaticKeyword {
    public static void main(String[] args) {
        //"1"
        System.out.println(Test.a);
        //"2" 
        Employee e1=new Employee(102,"amit")  ;
        e1.display();
        Employee e2=new Employee(102, "deepak");
        e2.display();
        //"3"
        CounterDemo c1=new CounterDemo();//1  //1
        CounterDemo c2=new CounterDemo();//2 //1
        CounterDemo c3=new CounterDemo();//3 //1
        
        //"1"
        x();
        //"2"
       Y.y();
       //"4"
       p();
       //"5"
       Staticdemo sd=new Staticdemo();
       sd.dis();
      }
      //==="6"===
      static{
        System.out.println("hello2");
      }
}
/*(1).static keyword , we can use only calss level variable */
/*(2).we can print only it without object creat */

class Test {
    static int a = 10;
}

/*the static variable can be used to refer to the common property or value for all the objects  */
class Employee{
    int emp_id ;
    String name;
    static String company="smart programming";
    Employee(int emp_id,String name){
        this.emp_id=emp_id;
        this.name=name;
    }
    void display(){
        System.out.println(emp_id+","+name+","+company);
    }
}
/*the static variable gets memory only once in the class area at the of class loading  */
class CounterDemo{
   static  int count=0;//  int count=0;
     CounterDemo(){
        count++;
        System.out.println(count);
     }
}
/* (1). static method belong to class not object*/
class X{
    static void x(){
       System.out.println("1");
    }
}
/*(2).static method can be called directly by class names and  does not need any object */
class Y{
    static void y(){
        System.out.println("1");
    }
}
/*(3).a static method can accesse only static data. it can't access non static data(instance data) */
class Z{
    // int i=10;
    static int i=10;
    static void z(){
        System.out.println(i);
    }
}
/* (4).a static methode can call only other static method and can't call a non static method */
class P{
    static void p(){
        q();
        System.out.println("1");
    }
    static void q(){
        System.out.println("2");
    }
}
/*(5).a static method can't refer to "this" or "super" keyword in  any way */
class Staticdemo{
    int i=10;
    void dis(){
        System.out.println(this.i);
    }
}
/*====("static block")=static block execute automatically when the class is loaded in the memory   */
class staticBlockDemo{
    static{
        System.out.println("hello1");
    }
    static{
        System.out.println("hello3");
    }
}