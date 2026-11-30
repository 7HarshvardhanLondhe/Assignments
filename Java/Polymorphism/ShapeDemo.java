
class Shape {
    double area;

    void calculateArea() {
        System.out.println("Calculating Shape Area");
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    void calculateArea() {
        area = Math.PI * radius * radius;
        System.out.println("Circle Area: " + area);
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    void calculateArea() {
        area = 0.5 * base * height;
        System.out.println("Triangle Area: " + area);
    }
}

class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    void calculateArea() {
        area = length * breadth;
        System.out.println("Rectangle Area: " + area);
    }
}

public class ShapeDemo {
    public static void main(String[] args) {

        Shape s;

        s = new Circle(7);
        s.calculateArea();

        s = new Triangle(10, 5);
        s.calculateArea();

        s = new Rectangle(10, 4);
        s.calculateArea();
    }
}
