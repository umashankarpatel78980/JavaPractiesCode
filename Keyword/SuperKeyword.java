public class SuperKeyword {
    public static void main(String[] args) {
        //"1"
        Text t = new Text();
        t.show(30);
        //"2"
        B b= new B();
        b.show();
        //"3"
        Y y =new Y();
        
    }
}
/*super keyword refres to the immediate parent class instance variable */
class Test {
    int i = 10;
}

class Text extends Test {
    int i = 20;

    void show(int i) {
        System.out.println(i);// 30
        System.out.println(this.i);// 20
        System.out.println(super.i);// 10
    }
} 
/*super keyword refres to the immediate parent class method */
class A{
    void m1(){
      System.out.println("i am in class A");
    }
}
class B extends A{
    void m1(){
      System.out.println("i am in class B");
    }
     void show(){
        m1();
        super.m1();
     }
}
/*super () can be used to invoke immedeate parent class constructor */
class X{
    X(){
      System.out.println("i am in class X");
    }
}
class Y extends X{
    Y(int a){
        System.out.println("i am paramiterised constructorin y class");
    }
    Y(){
        
        super();
        System.out.println("i am in class Y");
    }
}