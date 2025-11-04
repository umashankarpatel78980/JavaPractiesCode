package homeworkAjaysir;

import java.util.Scanner;

public class ShapeArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the radius of circle: ");
        double r = sc.nextDouble();
        Circle c = new Circle(r);
        System.out.println("Circle output: " + c.calculateArea());
        System.out.print("Enter the length of the rectangle: ");
        double l = sc.nextDouble();
        System.out.print("Enter the width of the rectangle: ");
        double w = sc.nextDouble();
        Rectangle r1 = new Rectangle(l, w);
        System.out.println("Rectangle output: " + r1.calculateArea());
    }
}

interface Shape {
    double calculateArea();
}

class Circle implements Shape {
    double r;

    public Circle(double r) {
        this.r = r;
    }

    public double calculateArea() {
        return (3.14 * r * r);
    }
}

class Rectangle implements Shape {
    double l;
    double w;

    public Rectangle(double l, double w) {
        this.l = l;
        this.w = w;
    }

    public double calculateArea() {
        return l * w;
    }
}
