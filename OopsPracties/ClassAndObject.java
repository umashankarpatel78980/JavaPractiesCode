public class ClassAndObject {
    public void eat() {
        System.out.println("I am eating");
    }

    public static void main(String args[]) {
        System.out.println("1");
        // =========("Creat object")==========
        ClassAndObject co = new ClassAndObject();
        co.eat();
        Animal buzo = new Animal();
        buzo.run();
        buzo.fly();

    }

}

// ============("class")===========
class Animal {
    public void fly() {
        System.out.println("I am flying");
    }

    public void run() {
        System.out.println("I am running");
    }
}
