package homeworkAjaysir;

public class Vehicle {
    public void speed() {
        System.out.println("speed varies for diffrent vehicles.");
    }

    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.speed();
        Vehicle v1 = new Car();
        v1.speed();
        Vehicle v2 = new Bike();
        v2.speed();
    }
}

class Car extends Vehicle {
    public void speed() {
        System.out.println("The car speed is 120 km/h.");
    }
}

class Bike extends Vehicle {
    public void speed() {
        System.out.println("The bike speed is 80 km/h.");
    }
}
