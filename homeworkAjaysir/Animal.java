package homeworkAjaysir;

public class Animal {
    public void makeSound() {
        System.out.println("Some generic Sound");
    }

    public static void main(String[] args) {
        Animal a = new Animal();
        a.makeSound();
        Animal a1 = new Dog();
        a1.makeSound();
        Cat a2 = new Cat();
        a2.makeSound();
    }
}

class Dog extends Animal {
    public void makeSound() {
        System.out.println("Woof Woof");
    }
}

class Cat extends Animal {
    public void makeSound() {
        System.out.println("Meow Meow");
    }
}
