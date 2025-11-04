public class Abstraction {
    public static void main(String[] args) {
       Car c =new Car();
       c.start();
       c.show();
    //    Scooter s=new Scooter();
    //    s.start(); 
    //    s.show();
    }
}
//=========(Abstraction achive by "abstract class")==========
abstract class Vehical{
    abstract void start();
    abstract void show();
}
class Car extends Vehical{
    void start(){
        System.out.println("car start with key");
    }
    void show(){
        System.out.println("car show only matalic body");
    }
}
// class Scooter extends Vehical{
//     void start(){
//         System.out.println("scooter start with kick");
//     }
//     void show(){
//         System.out.println("scooter show almost the part");
//     }
// }