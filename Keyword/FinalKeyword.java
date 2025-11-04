public class FinalKeyword {

    public static void main(String[] args) {
        //"1"
        A a = new A();
        a.show();
        a.display();
        //"2"
        Test t =new Test();
        t.m1();
        //"3"
        Type ty=new Type();
        ty.m1();
    }
}
/*if we creat any final variable ,it become constant we can't change the value of final variable */
class A {
     final int i = 10;// int i=10;
    void show() {
        i = i + 20;//30
    }
    void display() {
        System.out.println(i);
    }
}
/*if we crete any final method ,we can't override it */
class Text{
   final void m1(){
        System.out.println("i am in class text");
    }
}
class Test extends Text{
    void m1(){
        System.out.println("i am in class test");
    }

}
/*if we creat any final class , we can't exands it or inherit it */
final class Demo{
    void m1(){
        System.out.println("i am in class demo ");
    }
}
class Type extends Demo{
    void m1(){
        System.out.println("i am in class type");
    }

}