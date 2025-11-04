public class ThisKeword {
    public static void main(String[] args) {
        // "1"
        Text t = new Text();
        t.show(13, "abc");
        t.display();
        // "2"
        Test te = new Test();
        te.show(14, "def");
        // "3"
        Time ti = new Time(12);
        // "4"
        ThisDemo td = new ThisDemo();
        td.m2();
        //"5"
        Type1 ty =new Type1();
        ty.m1();
        //"6"
        Demo d =new Demo();
        d.demo1();
    }
}

/* (1).this keyword can be used to refer current class instance variable */
class Text {
    int i;
    String s;

    void show(int i, String s) {
        this.i = i;
        this.s = s;
    }

    void display() {
        System.out.println(i + "," + s);
    }
}

/* (2).this keyword can be used to invoke current class methed */
class Test {
    int i;
    String s;

    void show(int i, String s) {
        this.i = i;
        this.s = s;
        this.display();// display();
    }

    void display() {
        System.out.println(i + "," + s);
    }
}

/* (3).this () can be used to invoke current class constructor */
class Time {
    Time() {
        System.out.println("no argument constructor");
    }

    Time(int a) {
        this();
        System.out.println("paramiterised constructor");
    }
}

/* (4).this can be used to pass as an argument in the method call */
class ThisDemo {
    void m1(ThisDemo td) {
        System.out.println("i'm in m1 methode");
    }

    void m2() {
        m1(this);
        System.out.println("i'm in m2 methode");
    }
}
/*(5).this keyword can be used to pass as an argument in the constructor call */
class Type{
    Type(Type1 t1){
        System.out.println("test class constructor");
    }
}
class Type1{
    void m1(){
        Type t=new Type(this);
    }
}
/*(6). this keyword can be used to return the current class instance from the method */
class Demo{
    Demo demo1(){
      return this;
    }
}