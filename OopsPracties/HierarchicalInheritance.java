public class HierarchicalInheritance {
    public static void main(String[] args) {
        Animal a = new Animal();
        a.eat();
        // a.run();/* we can not call method of child class by using object of perent
        // class*/
        // a.fear();/* we can not call method of child class by using object of perent
        // class*/
        Dog d = new Dog();
        d.eat();
        d.run();
        // d.fear();/* we can not call method of child class by using object of perent
        // class*/
        Cat c = new Cat();
        c.eat();
       // c.run();/* we can not call method of child class by using object of perent
        // class*/
        c.fear();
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

class Cat extends Animal {
    public void fear() {
        System.out.println("It is fear by dog ");
    }
}