package homeworkAjaysir;

import java.util.Scanner;

public class ShapeAreaCalculate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the radius of circle:");
        double r = sc.nextDouble();
        System.out.println("enter the length of the rectangle:");
        double l = sc.nextDouble();
        System.out.println("enter the width of the rectangle:");
        double w = sc.nextDouble();
        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle(r);
        shapes[1] = new Rectangle(l, w);
        shapes[2] = new Shape();
        for (Shape shape : shapes) {
            shape.calculateArea();
        }
    }
}

class Shape {
    public void calculateArea() {
        System.out.println("Area calculation not defined for Shape.");
    }

}

class Circle extends Shape {
    private double r;

    public Circle(double r) {
        this.r = r;
    }

    public void calculateArea() {
        System.out.println("area of circle: " + Math.PI * r * r);
    }
}

class Rectangle extends Shape {
    private double l;
    private double w;

    public Rectangle(double l, double w) {
        this.l = l;
        this.w = w;
    }

    public void calculateArea() {
        double area = l * w;
        System.out.println("area of rectangle: " + area);
    }
}
