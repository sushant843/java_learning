interface Shape {
    double getArea();
}
class Rectangle implements Shape {
    double length, breadth;
    
    Rectangle(double l, double b) {
        length = l;
        breadth = b;
    }
    public double getArea() {
        return length * breadth;
    }
}
class Circle implements Shape {
    double radius;
    Circle(double r) {
        radius = r;
    }
    public double getArea() {
        return Math.PI * radius * radius;
    }
}
class Triangle implements Shape {
    double base, height;
    Triangle(double b, double h) {
        base = b;
        height = h;
    }
    public double getArea() {
        return 0.5 * base * height;
    }
}
public class ShapeDemo {
    public static void main(String[] args) {
        Shape r = new Rectangle(12, 5);
        Shape c = new Circle(20);
        Shape t = new Triangle(8, 9);
        System.out.println("Area of Rectangle = " + r.getArea());
        System.out.println("Area of Circle = " + c.getArea());
        System.out.println("Area of Triangle = " + t.getArea());
    }
}
