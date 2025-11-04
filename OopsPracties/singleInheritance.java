public class singleInheritance {
    public static void main(String[] args) {
        Animal a = new Animal();
        a.eat();
       // a.run();/* we can not call method of child class by using object of perent class*/
        Dog d = new Dog();
        d.eat();
        d.run();
    }
}

class Animal {
    public void eat() {
        System.out.println("It is eating");
    }
}

class Dog extends Animal {
    public void run() {
        System.out.println("It is running");
    }
}

